import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { AsistenciaService } from '../../service/asistencia-service';
import { EmpleadoService } from '../../service/empleado-service';
import { Empleado } from '../../model/empleado';
import { Asistencia } from '../../model/asistencia';

@Component({
  selector: 'app-registro-asistencia',
  standalone: true,
  imports: [CommonModule, RouterModule, FormsModule],
  templateUrl: './registro-asistencia.html',
  styleUrl: './registro-asistencia.css'
})
export class RegistroAsistencia implements OnInit {
  empleados: Empleado[] = [];
  empleadoSeleccionadoId: number = 0;
  empleadoSeleccionado: Empleado | null = null;
  estadoActual: string = '';
  mensaje: string = '';
  esExito: boolean = false;
  
  // Información de la asistencia actual
  asistenciaHoy: Asistencia | null = null;
  puedeRegistrarEntrada: boolean = false;
  puedeRegistrarSalida: boolean = false;

  constructor(
    private asistenciaService: AsistenciaService,
    private empleadoService: EmpleadoService
  ) {}

  ngOnInit(): void {
    this.cargarEmpleados();
  }

  cargarEmpleados(): void {
    this.empleadoService.cargarEmpleados().subscribe({
      next: (empleados) => {
        this.empleados = empleados;
      },
      error: (error) => {
        console.error('Error cargando empleados:', error);
        this.mostrarMensaje('Error al cargar empleados', false);
      }
    });
  }

  onEmpleadoChange(): void {
    if (this.empleadoSeleccionadoId) {
      this.empleadoSeleccionado = this.empleados.find(emp => emp.id === this.empleadoSeleccionadoId) || null;
      this.verificarEstadoActual();
    } else {
      this.empleadoSeleccionado = null;
      this.limpiarEstado();
    }
  }

verificarEstadoActual(): void {
  if (!this.empleadoSeleccionadoId) return;

  console.log('🔍 Verificando estado para empleado:', this.empleadoSeleccionadoId);

  this.asistenciaService.getAsistenciasHoy().subscribe({
    next: (asistenciasHoy) => {
      console.log('📊 Asistencias de hoy encontradas:', asistenciasHoy);
      
      // 🎯 SOLUCIÓN: Convertir a número para comparar correctamente
      const asistencia = asistenciasHoy.find(a => 
        Number(a.empleado?.id) === Number(this.empleadoSeleccionadoId)
      );
      
      console.log('👤 Asistencia del empleado:', asistencia);
      
      if (asistencia) {
        this.asistenciaHoy = asistencia;
        this.estadoActual = `✅ Registrado - Entrada: ${this.formatearHora(asistencia.horaEntrada)}`;
        this.puedeRegistrarSalida = !asistencia.horaSalida;
        this.puedeRegistrarEntrada = false;
        console.log('🔓 Puede registrar salida?:', this.puedeRegistrarSalida);
      } else {
        console.log('⏰ Empleado NO ha registrado hoy');
        this.estadoActual = '⏰ Pendiente de entrada';
        this.puedeRegistrarEntrada = true;
        this.puedeRegistrarSalida = false;
        this.asistenciaHoy = null;
      }
    },
    error: (error) => {
      console.error('❌ Error obteniendo asistencias hoy:', error);
    }
  });
}

  registrarEntrada(): void {
    if (!this.empleadoSeleccionadoId) {
      this.mostrarMensaje('Seleccione un empleado', false);
      return;
    }

    this.asistenciaService.registrarEntrada(this.empleadoSeleccionadoId).subscribe({
      next: (asistencia) => {
        this.mostrarMensaje(`✅ Entrada registrada: ${asistencia.estado} a las ${this.formatearHora(asistencia.horaEntrada)}`, true);
        this.verificarEstadoActual(); // Actualizar estado
      },
      error: (error) => {
        console.error('Error registrando entrada:', error);
        this.mostrarMensaje(`❌ Error: ${error.error?.error || 'No se pudo registrar la entrada'}`, false);
      }
    });
  }

  registrarSalida(): void {
    if (!this.empleadoSeleccionadoId) {
      this.mostrarMensaje('Seleccione un empleado', false);
      return;
    }

    this.asistenciaService.registrarSalida(this.empleadoSeleccionadoId).subscribe({
      next: (asistencia) => {
        this.mostrarMensaje(`✅ Salida registrada a las ${this.formatearHora(asistencia.horaSalida)}`, true);
        this.verificarEstadoActual(); // Actualizar estado
      },
      error: (error) => {
        console.error('Error registrando salida:', error);
        this.mostrarMensaje(`❌ Error: ${error.error?.error || 'No se pudo registrar la salida'}`, false);
      }
    });
  }

  mostrarMensaje(mensaje: string, esExito: boolean): void {
    this.mensaje = mensaje;
    this.esExito = esExito;
    
    // Auto-ocultar mensaje después de 5 segundos
    setTimeout(() => {
      this.mensaje = '';
    }, 5000);
  }

  formatearHora(hora: string): string {
    if (!hora) return '--:--';
    return hora.substring(0, 5);
  }

  limpiarEstado(): void {
    this.estadoActual = '';
    this.puedeRegistrarEntrada = false;
    this.puedeRegistrarSalida = false;
    this.asistenciaHoy = null;
  }

  getHoraActual(): string {
    return new Date().toLocaleTimeString('es-ES', { hour: '2-digit', minute: '2-digit' });
  }
}