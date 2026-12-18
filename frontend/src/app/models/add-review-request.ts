export interface AddReviewRequest {
  tripId: number;
  passengerId: number;
  driverId: number;
  rating: number;
  comment: string;
}