import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, ActivatedRoute, RouterModule } from '@angular/router';
import { Empleado } from '../../model/empleado';
import { EmpleadoService } from '../../service/empleado-service';

@Component({
  selector: 'app-formulario-empleado',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './formulario-empleado.html',
  styleUrl: './formulario-empleado.css'
})
export class FormularioEmpleado implements OnInit {
  empleado: Empleado = {
    nombre: '',
    apellido: '',
    email: '',
    cargo: '',
    salario: 0,
    area: ''
  };

  esEdicion: boolean = false;
  areas: string[] = ['Ventas', 'TI', 'RRHH', 'Marketing', 'Contabilidad', 'Producción', 'Administración'];

  constructor(
    private empleadoService: EmpleadoService,
    private router: Router,
    private route: ActivatedRoute
  ) {}

  ngOnInit(): void {
    const id = this.route.snapshot.params['id'];
    if (id) {
      this.esEdicion = true;
      this.cargarEmpleado(Number(id));
    }
  }

  cargarEmpleado(id: number): void {
    this.empleadoService.obtenerEmpleadoPorId(id).subscribe({
      next: (empleado) => {
        this.empleado = empleado;
      },
      error: (error) => {
        console.error('Error cargando empleado:', error);
        alert('Error al cargar empleado');
      }
    });
  }

  guardarEmpleado(): void {
    if (this.validarFormulario()) {
      this.empleadoService.guardarEmpleado(this.empleado).subscribe({
        next: () => {
          alert(`Empleado ${this.esEdicion ? 'actualizado' : 'creado'} exitosamente`);
          this.router.navigate(['/empleados']);
        },
        error: (error) => {
          console.error('Error guardando empleado:', error);
          alert('Error al guardar empleado');
        }
      });
    }
  }

  validarFormulario(): boolean {
    if (!this.empleado.nombre || !this.empleado.apellido || !this.empleado.email || 
        !this.empleado.cargo || !this.empleado.area || !this.empleado.salario) {
      alert('Por favor, complete todos los campos');
      return false;
    }
    return true;
  }
}