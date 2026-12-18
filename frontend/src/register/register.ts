
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';

import { AuthService } from '../app/services/auth-service';
import { RegisterRequest } from '../app/models/register-request';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [FormsModule, RouterLink],
  templateUrl: './register.html',
  styleUrls: ['./register.css']
})
export class Register {

  fullName = '';
  email = '';
  phoneNumber = '';
  password = '';
  role = 'PASSENGER';

  loading = false;
  errorMessage = '';

  constructor(
    private authService: AuthService,
    private router: Router
  ) {}

  onSubmit(): void {

    this.loading = true;
    this.errorMessage = '';

    const registerData: RegisterRequest = {
      fullName: this.fullName,
      email: this.email,
      phoneNumber: this.phoneNumber,
      password: this.password,
      role: this.role
    };

    this.authService.register(registerData).subscribe({

      next: (response) => {
        this.loading = false;

        console.log('Register successful:', response);

        this.router.navigateByUrl('/login');
      },

      error: (error) => {
        this.loading = false;

        this.errorMessage =
          error.error?.message || 'Registration failed. Please try again.';

        console.log('Register Error:', error);
      }

    });
  }
}
