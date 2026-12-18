
import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

import { RouterLink } from '@angular/router';

import { DriverService } from '../app/services/driver-service';
import { TripService } from '../app/services/trip-service';
import { ReviewsService } from '../app/services/reviews-service';

import { Reviews } from '../app/models/reviews';
import { Router } from '@angular/router';

@Component({
  selector: 'app-driver',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './driver.html',
  styleUrls: ['./driver.css']
})
export class Driver implements OnInit {

  driver: any = null;
  availableTrips: any[] = [];
  myTrips: any[] = [];

  reviews: Reviews[] = [];
  reviewsLoading = false;

  loading = true;
  message = '';
  errorMessage = '';

  selectedTripId: number | null = null;
  offerPrice: number | null = null;

constructor(
  private driverService: DriverService,
  private tripService: TripService,
  private reviewsService: ReviewsService,
  private router: Router
) {}

  ngOnInit(): void {
    this.loadDriver();
  }

  loadDriver(): void {
    const userId = Number(localStorage.getItem('userId'));

    if (!userId) {
      this.errorMessage = 'Please login again.';
      this.loading = false;
      return;
    }

    this.driverService.getDriverByUserId(userId).subscribe({
      next: (response) => {
        this.driver = response;
        this.loading = false;

        this.loadTrips();
        this.loadReviews();
      },
      error: (error: any) => {
        this.loading = false;
        this.errorMessage = 'Failed to load driver profile.';
        console.log(error);
      }
    });
  }

  loadTrips(): void {
    if (!this.driver) return;

    this.tripService.getAvailableTrips(this.driver.id).subscribe({
      next: (response) => {
        this.availableTrips = response;
      },
      error: (error) => console.log('Available Trips Error:', error)
    });

    this.tripService.getDriverTrips(this.driver.id).subscribe({
      next: (response) => {
        this.myTrips = response;
      },
      error: (error: any) => console.log('My Trips Error:', error)
    });
  }

  loadReviews(): void {
    if (!this.driver) return;

    this.reviewsLoading = true;

    this.reviewsService.getReviewsByDriverId(this.driver.id).subscribe({
      next: (response) => {
        this.reviews = response;
        this.reviewsLoading = false;
      },
      error: (error) => {
        this.reviewsLoading = false;
        console.log('Load Driver Reviews Error:', error);
      }
    });
  }

  getAverageRating(): number {
    if (this.reviews.length === 0) return 0;

    const total = this.reviews.reduce(
      (sum, review) => sum + review.rating, 0
    );

    return total / this.reviews.length;
  }

  toggleAvailability(): void {
    if (!this.driver) return;

    const newAvailability = !this.driver.available;

    this.driverService.updateAvailability(
      this.driver.id,
      newAvailability
    ).subscribe({
      next: (response) => {
        this.driver = response;
        this.message = newAvailability
          ? 'You are now online.'
          : 'You are now offline.';
        this.errorMessage = '';
      },
      error: (error: any) => {
        this.errorMessage = 'Failed to update availability.';
        console.log(error);
      }
    });
  }

  selectTrip(tripId: number): void {
    this.selectedTripId = this.selectedTripId === tripId ? null : tripId;
    this.offerPrice = null;
  }

  acceptTrip(tripId: number): void {
    if (!this.driver || this.offerPrice === null || this.offerPrice <= 0) {
      this.errorMessage = 'Please enter a valid trip price.';
      return;
    }

    this.tripService.acceptTrip(
      tripId,
      this.driver.id,
      this.offerPrice
    ).subscribe({
      next: () => {
        this.message = `Trip #${tripId} accepted successfully.`;
        this.errorMessage = '';
        this.selectedTripId = null;
        this.offerPrice = null;
        this.loadTrips();
      },
      error: (error: any) => {
        this.errorMessage = 'Failed to accept this trip.';
        console.log(error);
      }
    });
  }

  updateStatus(tripId: number, status: string): void {
    this.tripService.updateTripStatus(tripId, status).subscribe({
      next: () => {
        this.message = `Trip #${tripId} status updated.`;
        this.errorMessage = '';
        this.loadTrips();
      },
      error: (error: any) => {
        this.errorMessage = 'Failed to update trip status.';
        console.log(error);
      }
    });
  }

  declineTrip(tripId: number): void {
    this.tripService.declineTrip(tripId, this.driver.id).subscribe({
      next: () => {
        this.message = 'Trip declined.';
        this.errorMessage = '';
        this.loadTrips();
      },
      error: (error) => {
        this.errorMessage = 'Failed to decline trip.';
        console.log(error);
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
