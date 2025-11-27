import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { Asistencia } from '../../model/asistencia';
import { Empleado } from '../../model/empleado';
import { AsistenciaService } from '../../service/asistencia-service';
import { EmpleadoService } from '../../service/empleado-service';

@Component({
  selector: 'app-dashboard-admin',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './dashboard-admin.html',
  styleUrl: './dashboard-admin.css'
})
export class DashboardAdmin implements OnInit{

  fechaActual: Date = new Date();
  asistenciasHoy: Asistencia[] = [];
  empleados: Empleado[] = [];
  
  estadisticas = {
    presentes: 0,
    tardanzas: 0,
    ausentes: 0,
    totalEmpleados: 0
  };

  constructor(
    private asistenciaService: AsistenciaService,
    private empleadoService: EmpleadoService
  ) {}

  ngOnInit(): void {
    this.cargarDatos();
  }

  cargarDatos(): void {
    // Cargar asistencias de hoy
    this.asistenciaService.getAsistenciasHoy().subscribe({
      next: (asistencias) => {
        this.asistenciasHoy = asistencias;
        this.calcularEstadisticas(asistencias);
      },
      error: (error) => {
        console.error('Error cargando asistencias:', error);
      }
    });

    // Cargar empleados para el total
    this.empleadoService.cargarEmpleados().subscribe({
      next: (empleados) => {
        this.empleados = empleados;
        this.estadisticas.totalEmpleados = empleados.length;
      },
      error: (error) => {
        console.error('Error cargando empleados:', error);
      }
    });
  }

  calcularEstadisticas(asistencias: Asistencia[]): void {
    this.estadisticas.presentes = asistencias.filter(a => a.estado === 'PRESENTE').length;
    this.estadisticas.tardanzas = asistencias.filter(a => a.estado === 'TARDANZA').length;
    this.estadisticas.ausentes = asistencias.filter(a => a.estado === 'AUSENTE').length;
  }

  getBadgeClass(estado: string): string {
    switch (estado) {
      case 'PRESENTE': return 'badge bg-success';
      case 'TARDANZA': return 'badge bg-warning';
      case 'AUSENTE': return 'badge bg-danger';
      default: return 'badge bg-secondary';
    }
  }

  // Método para formatear fecha sin pipe
  getFechaFormateada(): string {
    return this.fechaActual.toLocaleDateString('es-ES', {
      weekday: 'long',
      year: 'numeric',
      month: 'long',
      day: 'numeric'
    });
  }

  refrescar(): void {
    this.cargarDatos();
  }
}
