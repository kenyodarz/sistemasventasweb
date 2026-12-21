import { Component, OnInit } from '@angular/core';
import {
  FormBuilder,
  FormGroup,
  FormControl,
  Validators,
  ReactiveFormsModule,
  FormsModule,
} from '@angular/forms';
import { Router } from '@angular/router';
import { NotificationService } from 'src/app/shared/ui/notification.service';
import { EmpleadoService } from 'src/app/core/services/empleado.service';
import { TokenStorageService } from 'src/app/core/services/token-storage.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [FormsModule, ReactiveFormsModule],
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css'],
})
export class LoginComponent implements OnInit {
  isLoggedIn = false;
  isLoginFailed = false;
  errorMessage = '';
  roles: string[] = [];
  loginForm!: FormGroup;

  constructor(
    private readonly empleadoService: EmpleadoService,
    private readonly router: Router,
    private readonly tokenStorage: TokenStorageService,
    private readonly fb: FormBuilder,
    private readonly notificationService: NotificationService
  ) {}

  ngOnInit(): void {
    this.loginForm = this.fb.group({
      username: new FormControl('', Validators.required),
      password: new FormControl(
        '',
        Validators.compose([Validators.required, Validators.minLength(3)])
      ),
    });
  }

  onSubmit() {
    this.empleadoService.login(this.loginForm.value).subscribe({
      next: (data) => {
        this.tokenStorage.guardarToken(data.token);
        this.tokenStorage.guardarUsuario({
          idEmpleado: data.idEmpleado,
          user: data.username,
          nombres: data.nombres ?? data.username,
        });
        this.isLoginFailed = false;
        this.isLoggedIn = true;
        this.notificationService.add({
          severity: 'success',
          summary: '¡¡¡Correcto!!!',
          detail: `Bienvenido ${data.username}`,
        });
        this.router.navigate(['/resume']);
      },
      error: (err) => {
        this.errorMessage = err.error?.detail ?? err.error ?? 'Credenciales inválidas';
        this.isLoginFailed = true;
        this.notificationService.add({
          severity: 'error',
          summary: 'Login failed:',
          detail: this.errorMessage,
        });
      },
    });
  }
}
