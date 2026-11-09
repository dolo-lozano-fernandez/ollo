import { Component } from '@angular/core';
import { Logo } from '../../components/logo/logo';

@Component({
  imports: [Logo],
  selector: 'app-login',
  styleUrl: './login.css',
  templateUrl: './login.html',
})
export class Login {}
