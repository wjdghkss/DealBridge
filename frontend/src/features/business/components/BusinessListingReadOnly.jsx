import { ListingBadge } from '../../../shared/ui/Badge';
import { EmptyState } from '../../../shared/ui/Feedback';

export default function BusinessListingReadOnly({ listings = [] }) {
  const active = listings.filter(listing => listing.active);
  if (!active.length) return <EmptyState title="공개된 품목이 없습니다." />;
  return <div className="readonly-listings">{active.map(listing => <article key={listing.id} className="readonly-listing"><div className="row"><h3>{listing.title}</h3><ListingBadge type={listing.listingType} /></div><p>{listing.description}</p><small className="muted">{listing.deliveryType === 'REGULAR' ? '정기 납품' : listing.deliveryType === 'ONCE' ? '일회 납품' : listing.deliveryType === 'BOTH' ? '정기·일회 납품' : '납품 방식 협의'}</small></article>)}</div>;
}
