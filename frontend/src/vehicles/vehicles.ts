
import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';

import { VehicleService } from '../app/services/vehicle-service';
import { Vehicle as VehicleModel } from '../app/models/vehicle';
import { VehicleType } from '../app/models/vehicle-type';
import { AddVehicleRequest } from '../app/models/add-vehicle-request';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-vehicles',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './vehicles.html',
  styleUrl: './vehicles.css'
})
export class VehiclesComponent implements OnInit {

  driverId = 0;
  vehicles: VehicleModel[] = [];
  vehicleTypes: VehicleType[] = [];

  plateNumber = '';
  vehicleTypeId = 0;

  loading = false;
  errorMessage = '';
  successMessage = '';

  constructor(
    private vehicleService: VehicleService,
    private http: HttpClient
  ) {}

  ngOnInit(): void {
    this.loadDriver();
    this.loadVehicleTypes();
  }

  loadDriver(): void {
    const userId = localStorage.getItem('userId');

    if (!userId) {
      this.errorMessage = 'Please login first.';
      return;
    }

    this.http.get<any>(
      `http://localhost:8080/api/drivers/user/${userId}`
    ).subscribe({
      next: (driver) => {
        this.driverId = driver.id;
        this.loadVehicles();
      },
      error: () => {
        this.errorMessage = 'Could not load driver information.';
      }
    });
  }

  loadVehicleTypes(): void {
    this.vehicleService.getVehicleTypes().subscribe({
      next: (types) => this.vehicleTypes = types,
      error: () => this.errorMessage = 'Could not load vehicle types.'
    });
  }

  loadVehicles(): void {
    this.vehicleService.getDriverVehicles(this.driverId).subscribe({
      next: (vehicles) => this.vehicles = vehicles,
      error: () => this.errorMessage = 'Could not load vehicles.'
    });
  }

  addVehicle(): void {
    this.errorMessage = '';
    this.successMessage = '';

    if (!this.driverId || !this.plateNumber.trim() || !this.vehicleTypeId) {
      this.errorMessage = 'Please fill in all fields.';
      return;
    }

    const data: AddVehicleRequest = {
      driverId: this.driverId,
      plateNumber: this.plateNumber.trim(),
      vehicleTypeId: this.vehicleTypeId
    };

    this.loading = true;

    this.vehicleService.addVehicle(data).subscribe({
      next: () => {
        this.successMessage = 'Vehicle added successfully!';
        this.plateNumber = '';
        this.vehicleTypeId = 0;
        this.loading = false;
        this.loadVehicles();
      },
      error: () => {
        this.errorMessage = 'Could not add vehicle. Check the plate number.';
        this.loading = false;
      }
    });
  }

  getVehicleTypeName(typeId: number): string {
  const type = this.vehicleTypes.find(t => t.id === typeId);
  return type ? type.typeName : 'Unknown';
}
}
