
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import { AddTripRequest } from '../models/add-trip-request';

@Injectable({
  providedIn: 'root'
})
export class TripService {

  private apiUrl = 'http://localhost:8080/api/trips';

  constructor(private http: HttpClient) {}

  addTrip(data: AddTripRequest): Observable<any> {
    return this.http.post<any>(this.apiUrl, data);
  }

  getPassengerTrips(passengerId: number): Observable<any[]> {
    return this.http.get<any[]>(
      `${this.apiUrl}/passenger/${passengerId}`
    );
  }

  getTripById(tripId: number): Observable<any> {
    return this.http.get<any>(`${this.apiUrl}/${tripId}`);
  }

  deleteTrip(tripId: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${tripId}`);
  }


getAllTrips(): Observable<any[]> {
  return this.http.get<any[]>(this.apiUrl);
}

getDriverTrips(driverId: number): Observable<any[]> {
  return this.http.get<any[]>(`${this.apiUrl}/driver/${driverId}`);
}

acceptTrip(tripId: number, driverId: number, price: number): Observable<any> {
  return this.http.put<any>(
    `${this.apiUrl}/${tripId}/accept`,
    { driverId, price }
  );
}

updateTripStatus(tripId: number, status: string): Observable<any> {
  return this.http.put<any>(
    `${this.apiUrl}/${tripId}/status`,
    { status }
  );
}


getAvailableTrips(driverId: number): Observable<any[]> {
  return this.http.get<any[]>(`${this.apiUrl}/available/${driverId}`);
}

declineTrip(tripId: number, driverId: number): Observable<void> {
  return this.http.put<void>(
    `${this.apiUrl}/${tripId}/decline/${driverId}`,
    {}
  );
}


}
