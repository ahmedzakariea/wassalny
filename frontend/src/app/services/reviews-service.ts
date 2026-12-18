import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import { AddReviewRequest } from '../models/add-review-request';
import { Reviews } from '../models/reviews';

@Injectable({
  providedIn: 'root'
})
export class ReviewsService {

  private apiUrl = 'http://localhost:8080/api/reviews';

  constructor(private http: HttpClient) {}

  addReview(review: AddReviewRequest): Observable<Reviews> {
    return this.http.post<Reviews>(this.apiUrl, review);
  }

  getReviewsByPassengerId(passengerId: number): Observable<Reviews[]> {
    return this.http.get<Reviews[]>(
      `${this.apiUrl}/passenger/${passengerId}`
    );
  }

  getReviewsByDriverId(driverId: number): Observable<Reviews[]> {
    return this.http.get<Reviews[]>(
      `${this.apiUrl}/driver/${driverId}`
    );
  }
}