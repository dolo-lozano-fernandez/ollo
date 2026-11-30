import { CreateUserRequest } from './../../models/create-user-request.model';
import { Component, inject, signal } from '@angular/core';
import { UserService } from '../../services/userService';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Role } from '../../models/create-user-response.model';
import { EMPTY } from 'rxjs';

@Component({
  imports: [ReactiveFormsModule],
  selector: 'app-create-user',
  styleUrl: './create-user.css',
  templateUrl: './create-user.html',
})
export class CreateUser {
  private fb = inject(FormBuilder).nonNullable;
  userService = inject(UserService);

  successMessage = signal('');
  errorMessage = signal('');

  deactivateSuccessMessage = signal('');
  deactivateErrorMessage = signal('');

  public userForm = this.fb.group({
    userName: ['', Validators.required],
    password: ['', Validators.required],
    fullName: ['', Validators.required],
    role: this.fb.control<Role>('OPERATOR', Validators.required),
  });

  onSubmit() {
    if (this.userForm.invalid) {
      return;
    }

    const request: CreateUserRequest = this.userForm.getRawValue();

    this.userService.createUser(request).subscribe({
      next: () => {
        this.successMessage.set('Usuario creado');
        this.errorMessage.set('');
        this.userForm.reset();
      },
      error: (err) => {
        this.errorMessage.set(err.error?.message ?? 'No se pudo crear el usuario');
        this.successMessage.set('');
      },
    });
  }

  onDeactivate(userNameInput: HTMLInputElement) {
    const trimmedName = userNameInput.value.trim();
    if (trimmedName == '') {
      return;
    }
    this.userService.deactivateUser(trimmedName).subscribe({
      next: (user) => {
        this.deactivateSuccessMessage.set('Usuario desactivado ' + user.fullName);
        this.deactivateErrorMessage.set('');
        userNameInput.value = '';
      },
      error: (err) => {
        this.deactivateErrorMessage.set(err.error?.message ?? 'No se pudo desactivar el usuario');
        this.deactivateSuccessMessage.set('');
      },
    });
  }
}
