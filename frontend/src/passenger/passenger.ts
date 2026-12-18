
import { Component, OnInit, OnDestroy } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { interval, Subscription } from 'rxjs';

import { TripService } from '../app/services/trip-service';
import { ReviewsService } from '../app/services/reviews-service';

import { AddTripRequest } from '../app/models/add-trip-request';
import { AddReviewRequest } from '../app/models/add-review-request';
import { Reviews } from '../app/models/reviews';
import { Router } from '@angular/router';

@Component({
  selector: 'app-passenger',
  standalone: true,
  imports: [FormsModule, CommonModule],
  templateUrl: './passenger.html',
  styleUrls: ['./passenger.css']
})
export class Passenger implements OnInit, OnDestroy {

  pickupLocation = '';
  destination = '';

  loading = false;
  errorMessage = '';
  successMessage = '';

  trips: any[] = [];
  tripsLoading = false;
  selectedTrip: any = null;

  reviews: Reviews[] = [];
  ratingByTrip: { [key: number]: number } = {};
  commentByTrip: { [key: number]: string } = {};

  submittingReviewTripId: number | null = null;
  reviewMessage = '';
  reviewError = '';

  private refreshSubscription?: Subscription;

constructor(
  private tripService: TripService,
  private reviewsService: ReviewsService,
  private router: Router
) {}

  ngOnInit(): void {
    this.loadTrips();
    this.loadReviews();

    this.refreshSubscription = interval(3000).subscribe(() => {
      this.loadTrips();
    });
  }

  ngOnDestroy(): void {
    this.refreshSubscription?.unsubscribe();
  }

  loadTrips(): void {
    const passengerId = Number(localStorage.getItem('userId'));

    if (!passengerId) {
      this.errorMessage = 'Please login again.';
      return;
    }

    this.tripService.getPassengerTrips(passengerId).subscribe({
      next: (response) => {
        this.trips = response;

        this.trips.forEach(trip => {
          if (!this.ratingByTrip[trip.id]) {
            this.ratingByTrip[trip.id] = 5;
          }
        });

        if (this.selectedTrip) {
          this.selectedTrip =
            response.find(trip => trip.id === this.selectedTrip.id) ?? null;
        }

        this.tripsLoading = false;
      },
      error: (error) => {
        this.tripsLoading = false;
        console.log('Load Trips Error:', error);
      }
    });
  }

  loadReviews(): void {
    const passengerId = Number(localStorage.getItem('userId'));

    if (!passengerId) return;

    this.reviewsService.getReviewsByPassengerId(passengerId).subscribe({
      next: (response) => {
        this.reviews = response;
      },
      error: (error) => {
        console.log('Load Reviews Error:', error);
      }
    });
  }

  hasReviewed(tripId: number): boolean {
    return this.reviews.some(review => review.tripId === tripId);
  }

  submitReview(trip: any): void {
    const passengerId = Number(localStorage.getItem('userId'));
    const rating = this.ratingByTrip[trip.id];

    if (!passengerId || !trip.driverId) {
      this.reviewError = 'Unable to submit this review.';
      return;
    }

    if (trip.status !== 'COMPLETED') {
      this.reviewError = 'You can only review completed trips.';
      return;
    }

    if (this.hasReviewed(trip.id)) {
      this.reviewError = 'You have already reviewed this trip.';
      return;
    }

    if (!rating || rating < 1 || rating > 5) {
      this.reviewError = 'Please select a rating.';
      return;
    }

    const reviewData: AddReviewRequest = {
      tripId: trip.id,
      passengerId: passengerId,
      driverId: trip.driverId,
      rating: rating,
      comment: this.commentByTrip[trip.id] || ''
    };

    this.submittingReviewTripId = trip.id;
    this.reviewError = '';
    this.reviewMessage = '';

    this.reviewsService.addReview(reviewData).subscribe({
      next: (response) => {
        this.reviews.push(response);
        this.submittingReviewTripId = null;
        this.reviewMessage = `Your review for trip #${trip.id} was submitted successfully.`;
        this.commentByTrip[trip.id] = '';
      },
      error: (error) => {
        this.submittingReviewTripId = null;
        this.reviewError = 'Failed to submit your review. Please try again.';
        console.log('Add Review Error:', error);
      }
    });
  }

  viewTrip(trip: any): void {
    if (this.selectedTrip && this.selectedTrip.id === trip.id) {
      this.selectedTrip = null;
    } else {
      this.selectedTrip = trip;
    }
  }

  cancelTrip(tripId: number): void {
    const confirmed = window.confirm(
      'Are you sure you want to delete this trip?'
    );

    if (!confirmed) return;

    this.tripService.deleteTrip(tripId).subscribe({
      next: () => {
        this.trips = this.trips.filter(trip => trip.id !== tripId);

        if (this.selectedTrip && this.selectedTrip.id === tripId) {
          this.selectedTrip = null;
        }

        this.successMessage = `Trip #${tripId} deleted successfully.`;
        this.errorMessage = '';
      },
      error: (error) => {
        this.errorMessage = 'Failed to delete the trip.';
        console.log('Delete Trip Error:', error);
      }
    });
  }

  onRequestRide(): void {
    this.errorMessage = '';
    this.successMessage = '';

    const passengerId = Number(localStorage.getItem('userId'));

    if (!passengerId) {
      this.errorMessage = 'Please login again.';
      return;
    }

    const tripData: AddTripRequest = {
      passengerId: passengerId,
      pickupLocation: this.pickupLocation,
      destination: this.destination
    };

    this.loading = true;

    this.tripService.addTrip(tripData).subscribe({
      next: (response) => {
        this.loading = false;

        this.successMessage =
          `Your ride request #${response.id} has been submitted successfully!`;

        this.pickupLocation = '';
        this.destination = '';

        this.loadTrips();
      },
      error: (error) => {
        this.loading = false;
        this.errorMessage =
          'Failed to request your ride. Please try again.';

        console.log('Trip Error:', error);
      }
    });
  }

  scrollToSection(event: Event, sectionId: string): void {
    event.preventDefault();

    document.getElementById(sectionId)?.scrollIntoView({
      behavior: 'smooth',
      block: 'start'
    });
  }

  logout(): void {
  localStorage.removeItem('userId');
  localStorage.removeItem('userName');
  localStorage.removeItem('userRole');

  this.router.navigate(['/login']);
}
}
