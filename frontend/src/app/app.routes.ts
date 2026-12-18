
import { Routes } from '@angular/router';

import { Register } from '../register/register';
import { Login } from '../login/login';
import { Passenger } from '../passenger/passenger';
import { Driver } from '../driver/driver';
import { VehiclesComponent } from '../vehicles/vehicles';


export const routes: Routes = [
  { path: 'register', component: Register },
  { path: 'login', component: Login },
  { path: 'passenger', component: Passenger },
  { path: 'driver', component: Driver },
  { path: 'vehicles', component: VehiclesComponent },
  { path: '', redirectTo: 'register', pathMatch: 'full' },
  { path: '**', redirectTo: 'register' }
];
