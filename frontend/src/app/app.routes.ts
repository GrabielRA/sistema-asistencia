import { Routes } from '@angular/router';
import { ListaEmpleados } from './components/lista-empleados/lista-empleados';
import { FormularioEmpleado } from './components/formulario-empleado/formulario-empleado';
import { DashboardAdmin } from './components/dashboard-admin/dashboard-admin';
import { ListaAsistencias } from './components/lista-asistencias/lista-asistencias';
import { RegistroAsistencia } from './components/registro-asistencia/registro-asistencia';

export const routes: Routes = [
  // Rutas de Empleados (CRUD existente)
  { path: 'empleados', component: ListaEmpleados },
  { path: 'empleados/nuevo', component: FormularioEmpleado },
  { path: 'empleados/editar/:id', component: FormularioEmpleado },
  
  // Rutas de Asistencias (NUEVAS) - SIMPLIFICADAS
  { path: 'registro-asistencia', component: RegistroAsistencia },
  { path: 'lista-asistencias', component: ListaAsistencias },
  { path: 'dashboard', component: DashboardAdmin },
  
  // Rutas por defecto y redirecciones
  { path: '', redirectTo: '/dashboard', pathMatch: 'full' },
  { path: '**', redirectTo: '/dashboard' }
];