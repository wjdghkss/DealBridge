package com.teamProject.dealBridge.search.service;

import com.teamProject.dealBridge.business.entity.Business;
import com.teamProject.dealBridge.business.repository.BusinessRepository;
import com.teamProject.dealBridge.listing.entity.Listing;
import com.teamProject.dealBridge.listing.entity.ListingRegion;
import com.teamProject.dealBridge.listing.repository.ListingRepository;
import com.teamProject.dealBridge.listing.repository.ListingRegionRepository;
import com.teamProject.dealBridge.search.dto.BusinessSearchRequest;
import com.teamProject.dealBridge.search.dto.BusinessSearchResponse;
import com.teamProject.dealBridge.search.dto.PostPageResponse;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class BusinessSearchService {
    private final ListingRegionRepository listingRegionRepository;
    private final ListingRepository listingRepository;
    private final BusinessRepository businessRepository;

    // 검색 조건에 맞는 업체 목록 조회
    public PostPageResponse searchBusinesses(
            BusinessSearchRequest request,
            int page,
            int size
    ) {

        // 1. 페이지네이션
        if (page < 0 || size < 1 || size > 50) {
            throw new IllegalArgumentException(
                    "page는 0 이상, size는 1~50이어야 합니다."
            );
        }

        PageRequest pageable = PageRequest.of(
                page,
                size,
                Sort.by("id").descending()
        );

        // 2. 검색 조건 정리
        String keyword = normalize(request.keyword());
        String category = request.category();
        Long itemId = request.itemId();
        String region = request.region();
        String deliveryType = request.deliveryType();
        String listingType = request.listingType();

        // 3. 지역에 해당하는 활성 Listing 조회
        List<Listing> listings;

        if (region == null) {
            listings = listingRepository.findByActiveTrue();
        }
        else {
            //전지역과 필터지역으로 설정된 리스트뽑기
            List<ListingRegion> listingRegions =
                    listingRegionRepository.findByRegion_CodeIn(
                            List.of(region, "ALL")
                    );

            List<Long> listingIds = listingRegions.stream()
                    .map(lr -> lr.getListing().getId())
                    .distinct()
                    .toList();

            if (listingIds.isEmpty()) {
                return emptyResponse(page, size);
            }

            listings = listingRepository.findByIdInAndActiveTrue(
                    listingIds
            );
        }

        // 4. 나머지 조건 필터링
        List<Listing> filteredListings = listings.stream()

                // 품목명 검색
                .filter(l ->
                        keyword == null ||
                        containsIgnoreCase( l.getTitle(), keyword)||
                        containsIgnoreCase(l.getItem().getName(), keyword)
                )

                // 산업 카테고리
                .filter(l ->
                        category == null ||
                        l.getItem().getCategory().getName().equalsIgnoreCase(category)
                )

                // 표준 품목군 필터
                .filter(l ->
                        itemId == null || l.getItem().getId().equals(itemId)
                )

                // 거래 유형
                .filter(l ->
                        listingType == null||
                        (l.getListingType() != null && l.getListingType().equalsIgnoreCase(listingType)
                    )
                )

                // 납품 방식
                .filter(l ->
                    matchesDeliveryType(l.getDeliveryType(),deliveryType)
                )
                .toList();

        if (filteredListings.isEmpty()) {
            return emptyResponse(page, size);
        }

        // 5. 검색 조건에 일치한 업체 ID 추출
        List<Long> businessIds = filteredListings.stream()
                .map(l -> l.getBusiness().getId())
                .distinct()
                .toList();

        // 6. 업체 조회 및 페이지네이션
        Page<Business> businesses =
                businessRepository.findByIdIn(
                        businessIds,
                        pageable
                );

        // 7. 현재 페이지에 속한 업체의 검색 일치 품목만 DTO에 포함한다.
        Set<Long> pageBusinessIds = new HashSet<>();
        for (Business business : businesses.getContent()) {
            pageBusinessIds.add(business.getId());
        }

        Map<Long, List<BusinessSearchResponse.MatchedItem>> matchedItemMap = new HashMap<>();
        List<Long> matchedListingIds = new ArrayList<>();

        for (Listing listing : filteredListings) {
            Long businessId = listing.getBusiness().getId();
            if (!pageBusinessIds.contains(businessId)) {
                continue;
            }

            BusinessSearchResponse.MatchedItem item =
                    new BusinessSearchResponse.MatchedItem(
                            listing.getId(),
                            listing.getItem().getName(),
                            listing.getTitle(),
                            listing.getListingType()
                    );
            matchedItemMap.computeIfAbsent(businessId, id -> new ArrayList<>()).add(item);
            matchedListingIds.add(listing.getId());
        }

        // 8. 물품의 거래 가능 지역을 가져온다 (업체 소재지와 구분).
        Map<Long, Long> listingBusinessMap = new HashMap<>();
        for (Listing listing : filteredListings) {
            if (pageBusinessIds.contains(listing.getBusiness().getId())) {
                listingBusinessMap.put(listing.getId(), listing.getBusiness().getId());
            }
        }

        Map<Long, LinkedHashSet<String>> tradingRegions = new HashMap<>();
        if (!matchedListingIds.isEmpty()) {
            for (ListingRegion listingRegion :
                    listingRegionRepository.findByListing_IdIn(matchedListingIds)) {
                Long businessId = listingBusinessMap.get(listingRegion.getListing().getId());
                if (businessId == null) {
                    continue;
                }
                String regionName = "ALL".equals(listingRegion.getRegion().getCode())
                        ? "전국"
                        : listingRegion.getRegion().getName();
                tradingRegions.computeIfAbsent(businessId, id -> new LinkedHashSet<>())
                        .add(regionName);
            }
        }

        List<BusinessSearchResponse> content = new ArrayList<>();
        for (Business business : businesses.getContent()) {
            Long id = business.getId();
            LinkedHashSet<String> regions = tradingRegions.getOrDefault(id, new LinkedHashSet<>());
            // 전국 등록 물품이 하나라도 있다면 지역명 나열보다 전국으로 통일한다.
            List<String> regionNames = regions.contains("전국")
                    ? List.of("전국")
                    : new ArrayList<>(regions);
            content.add(BusinessSearchResponse.from(
                    business,
                    matchedItemMap.getOrDefault(id, List.of()),
                    regionNames
            ));
        }

        // 9. 페이지 응답 반환
        return new PostPageResponse(
                content,
                page,
                size,
                businesses.getTotalElements(),
                businesses.getTotalPages(),
                businesses.isFirst(),
                businesses.isLast()
        );
    }

    // 공백 정리
    private String normalize(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }

        return value.trim();
    }

    // 대소문자 구분 없는 문자열 포함 검색
    private boolean containsIgnoreCase(String value,String keyword) {

        return value != null &&
                value.toLowerCase(Locale.ROOT).contains(keyword.toLowerCase(Locale.ROOT));
    }

    // 납품 방식 비교
    private boolean matchesDeliveryType(String actual,String requested) {
        if (requested == null) {
            return true;
        }

        if (actual == null) {
            return false;
        }

        if (requested.equalsIgnoreCase("BOTH")) {
            return actual.equalsIgnoreCase("BOTH");
        }

        return actual.equalsIgnoreCase(requested)
                || actual.equalsIgnoreCase("BOTH");
    }

    // 검색 결과 없음
    private PostPageResponse emptyResponse(int page,int size) {
        return new PostPageResponse(
                List.of(),
                page,
                size,
                0L,
                0,
                page == 0,
                true
        );
    }
}