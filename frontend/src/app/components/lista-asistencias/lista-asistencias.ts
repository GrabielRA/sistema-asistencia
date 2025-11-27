import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { Asistencia } from '../../model/asistencia';
import { Empleado } from '../../model/empleado';
import { AsistenciaService } from '../../service/asistencia-service';
import { EmpleadoService } from '../../service/empleado-service';

@Component({
  selector: 'app-lista-asistencias',
  standalone: true,
  imports: [CommonModule, RouterModule, FormsModule],
  templateUrl: './lista-asistencias.html',
  styleUrl: './lista-asistencias.css'
})
export class ListaAsistencias implements OnInit {
  asistencias: Asistencia[] = [];
  asistenciasFiltradas: Asistencia[] = [];
  empleados: Empleado[] = [];
  
  // Filtros
  filtroFecha: string = '';
  filtroEmpleadoId: number = 0;
  filtroEstado: string = '';

  // Paginación
  paginaActual: number = 1;
  itemsPorPagina: number = 10;

  constructor(
    private asistenciaService: AsistenciaService,
    private empleadoService: EmpleadoService
  ) {}

  ngOnInit(): void {
    this.cargarAsistencias();
    this.cargarEmpleados();
  }

  cargarAsistencias(): void {
    this.asistenciaService.getAsistencias().subscribe({
      next: (asistencias) => {
        this.asistencias = asistencias;
        this.asistenciasFiltradas = asistencias;
        console.log('Asistencias cargadas:', asistencias.length);
      },
      error: (error) => {
        console.error('Error cargando asistencias:', error);
        alert('Error al cargar las asistencias');
      }
    });
  }

  cargarEmpleados(): void {
    this.empleadoService.cargarEmpleados().subscribe({
      next: (empleados) => {
        this.empleados = empleados;
      },
      error: (error) => {
        console.error('Error cargando empleados:', error);
      }
    });
  }

  aplicarFiltros(): void {
    this.asistenciasFiltradas = this.asistencias.filter(asistencia => {
      let coincide = true;

      // Filtro por fecha
      if (this.filtroFecha) {
        coincide = coincide && asistencia.fecha === this.filtroFecha;
      }

      // Filtro por empleado
      if (this.filtroEmpleadoId) {
        coincide = coincide && asistencia.empleado.id === this.filtroEmpleadoId;
      }

      // Filtro por estado
      if (this.filtroEstado) {
        coincide = coincide && asistencia.estado === this.filtroEstado;
      }

      return coincide;
    });

    this.paginaActual = 1; // Resetear a primera página
  }

  limpiarFiltros(): void {
    this.filtroFecha = '';
    this.filtroEmpleadoId = 0;
    this.filtroEstado = '';
    this.asistenciasFiltradas = this.asistencias;
    this.paginaActual = 1;
  }

  // Paginación
  get asistenciasPaginadas(): Asistencia[] {
    const inicio = (this.paginaActual - 1) * this.itemsPorPagina;
    const fin = inicio + this.itemsPorPagina;
    return this.asistenciasFiltradas.slice(inicio, fin);
  }

  get totalPaginas(): number {
    return Math.ceil(this.asistenciasFiltradas.length / this.itemsPorPagina);
  }

  cambiarPagina(pagina: number): void {
    this.paginaActual = pagina;
  }

  getBadgeClass(estado: string): string {
    switch (estado) {
      case 'PRESENTE': return 'badge bg-success';
      case 'TARDANZA': return 'badge bg-warning';
      case 'AUSENTE': return 'badge bg-danger';
      default: return 'badge bg-secondary';
    }
  }

  formatearHora(hora: string): string {
    if (!hora) return '--:--';
    return hora.substring(0, 5); // Mostrar solo HH:mm
  }

  formatearFecha(fecha: string): string {
    return new Date(fecha + 'T00:00:00').toLocaleDateString('es-ES');
  }

  // 🆕 MÉTODOS PARA EL HTML
  getMin(a: number, b: number): number {
    return Math.min(a, b);
  }

  getPaginas(): number[] {
    return Array.from({length: this.totalPaginas}, (_, i) => i + 1);
  }

  getRangoInicio(): number {
    return (this.paginaActual - 1) * this.itemsPorPagina + 1;
  }

  getRangoFin(): number {
    return Math.min(this.paginaActual * this.itemsPorPagina, this.asistenciasFiltradas.length);
  }
}