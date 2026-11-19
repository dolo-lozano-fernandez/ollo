import { Routes } from '@angular/router';
import { Layout } from './components/layout/layout';
import { Home } from './pages/home/home';
import { Alarms } from './pages/alarms/alarms';
import { Login } from './pages/login/login';
import { authGuard } from './guards/auth.guard';
import { Unauthorized } from './pages/unauthorized/unauthorized';
import { NotFound } from './pages/not-found/not-found';
import { ServerError } from './pages/server-error/server-error';
import { Forbidden } from './pages/forbidden/forbidden';
import { Trends } from './pages/trends/trends';
import { Demo } from './pages/demo/demo';
import { History } from './pages/history/history';
import { adminGuard } from './guards/admin.guard';
import { CreateUser } from './pages/create-user/create-user';
import { AuditLog } from './pages/audit-log/audit-log';
import { auditGuard } from './guards/audit.guard';
import { Configuration } from './pages/configuration/configuration';
import { configGuard } from './guards/config.guard';

export const routes: Routes = [
  {
    path: 'login',
    component: Login,
  },
  { path: 'unauthorized', component: Unauthorized },
  { path: 'server-error', component: ServerError },
  { path: 'forbidden', component: Forbidden },
  {
    path: '',
    component: Layout,
    canActivate: [authGuard],
    children: [
      { path: '', component: Home },
      { path: 'alarmas', component: Alarms },
      { path: 'tendencias', component: Trends },
      { path: 'demostracion', component: Demo, canActivate: [adminGuard] },
      { path: 'history', component: History },
      { path: 'usuarios', component: CreateUser, canActivate: [adminGuard] },
      { path: 'registro', component: AuditLog , canActivate: [auditGuard] },
      { path: 'configuracion', component: Configuration , canActivate: [configGuard] },
      { path: '**', component: NotFound },
    ],
  },
];
