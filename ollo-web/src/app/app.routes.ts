import { Routes } from '@angular/router';
import { Layout } from './components/layout/layout';
import { Home } from './pages/home/home';
import { Alarms } from './pages/alarms/alarms';
import { Login } from './pages/login/login';
import { authGuard } from './guards/auth.guard';

export const routes: Routes = [
  {
    path: 'login',
    component: Login,
  },
  {
    path: '',
    component: Layout,
    canActivate:[authGuard],
    children: [
      { path: 'home', component: Home },
      { path: 'alarmas', component: Alarms },
      // en el futuro: { path: 'alarmas', component: Alarmas }, etc.
    ],
  },
];
