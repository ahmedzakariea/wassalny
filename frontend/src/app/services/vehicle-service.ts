
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

import { Vehicle } from '../models/vehicle';
import { VehicleType } from '../models/vehicle-type';
import { AddVehicleRequest } from '../models/add-vehicle-request';

@Injectable({
  providedIn: 'root'
})
export class VehicleService {

  private vehicleUrl = 'http://localhost:8080/api/vehicles';
  private vehicleTypeUrl = 'http://localhost:8080/api/vehicle-types';

  constructor(private http: HttpClient) {}

  addVehicle(data: AddVehicleRequest): Observable<Vehicle> {
    return this.http.post<Vehicle>(this.vehicleUrl, data);
  }

  getDriverVehicles(driverId: number): Observable<Vehicle[]> {
    return this.http.get<Vehicle[]>(
      `${this.vehicleUrl}/driver/${driverId}`
    );
  }

  getVehicleTypes(): Observable<VehicleType[]> {
    return this.http.get<VehicleType[]>(this.vehicleTypeUrl);
  }
}
