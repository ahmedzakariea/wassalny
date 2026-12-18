
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';

import { AuthService } from '../app/services/auth-service';
import { AuthResponse } from '../app/models/auth-response';
import { LoginRequest } from '../app/models/login-request';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './login.html',
  styleUrls: ['./login.css']
})
export class Login {
  email = '';
  password = '';

  loading = false;
  errorMessage = '';
  successMessage = '';

  constructor(
    private authService: AuthService,
    private router: Router
  ) {}

  onSubmit(): void {
    this.errorMessage = '';
    this.successMessage = '';
    this.loading = true;

    const loginData: LoginRequest = {
      email: this.email,
      password: this.password
    };

    this.authService.login(loginData).subscribe({
      next: (response: AuthResponse) => {
        this.loading = false;

        const role = response.role?.trim().toUpperCase();

        localStorage.setItem('userId', String(response.id));
        localStorage.setItem('userName', response.fullName);
        localStorage.setItem('userRole', role ?? '');

        if (role === 'PASSENGER') {
          this.router.navigate(['/passenger']);
        } else if (role === 'DRIVER') {
          this.router.navigate(['/driver']);
        } else {
          this.errorMessage = `Unsupported role: ${role}`;
        }
      },
      error: (error: any) => {
        this.loading = false;
        this.errorMessage = 'Invalid email or password.';
        console.error('Login Error:', error);
      }
    });
  }
}
