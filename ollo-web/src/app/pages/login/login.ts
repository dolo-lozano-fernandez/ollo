import { Component, inject, signal } from '@angular/core';
import { Logo } from '../../components/logo/logo';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { AuthService } from '../../services/authService';
import { LoginRequest } from '../../models/login-request.model';
import { Router } from '@angular/router';

@Component({
  imports: [Logo, ReactiveFormsModule],
  selector: 'app-login',
  styleUrl: './login.css',
  templateUrl: './login.html',
})
export class Login {


  private fb = inject(FormBuilder).nonNullable
  private authService = inject(AuthService)
  private router = inject(Router)


  public loginForm =this.fb.group(
   {
    username:['', Validators.required],
    password:['', Validators.required]
   }
  )

  public errorMessage = signal('');

  onSubmit(){

    if(!this.loginForm.valid){
      console.log("Formulario invalido");
      return;

    }


    const loginrequest :LoginRequest ={
      username:this.loginForm.controls.username.value,
      password:this.loginForm.controls.password.value,
    }
    this.authService.login(loginrequest).subscribe({
      next:response=>this.router.navigate(['']),
      error:error=>this.errorMessage.set('Usuario o contraseña incorrectos'),
    })

  }
}
