import { Routes } from '@angular/router';
import { Layout } from './components/layout/layout';
import { Home } from './pages/home/home';
import { Alarms } from './pages/alarms/alarms';
import { Login } from './pages/login/login';
import { authGuard } from './guards/auth.guard';
import { Unauthorized } from './pages/unauthorized/unauthorized';
import { NotFound } from './pages/not-found/not-found';
import { ServerError } from './pages/server-error/server-error';

export const routes: Routes = [
  {
    path: 'login',
    component: Login,
  },
  { path: 'unauthorized', component: Unauthorized },
  { path: 'server-error', component: ServerError },
  {
    path: '',
    component: Layout,
    canActivate: [authGuard],
    children: [
      { path: '', component: Home },
      { path: 'alarmas', component: Alarms },
      // en el futuro: { path: 'alarmas', component: Alarmas }, etc.
      { path: '**', component: NotFound },
    ],
  },
];
