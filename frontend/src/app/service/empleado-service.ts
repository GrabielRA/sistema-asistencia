import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Empleado } from '../model/empleado';

@Injectable({
  providedIn:'root',
})
export class EmpleadoService {

private apiURL = "http://localhost:8080/api/empleados";

  constructor(private http: HttpClient) {}

  // Obtener todos los empleados
  cargarEmpleados(): Observable<Empleado[]> {
    return this.http.get<Empleado[]>(this.apiURL);
  }

  // Obtener un empleado por ID
  obtenerEmpleadoPorId(id: number): Observable<Empleado> {
    return this.http.get<Empleado>(`${this.apiURL}/${id}`);
  }

  // Crear nuevo empleado
  crearEmpleado(empleado: Empleado): Observable<Empleado> {
    return this.http.post<Empleado>(this.apiURL, empleado);
  }

  // Actualizar empleado existente
  actualizarEmpleado(id: number, empleado: Empleado): Observable<Empleado> {
    return this.http.put<Empleado>(`${this.apiURL}/${id}`, empleado);
  }

  // Eliminar empleado
  eliminarEmpleado(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiURL}/${id}`);
  }

  // Método combinado para crear/actualizar (si prefieres)
  guardarEmpleado(empleado: Empleado): Observable<Empleado> {
    if (empleado.id) {
      return this.actualizarEmpleado(empleado.id, empleado);
    } else {
      return this.crearEmpleado(empleado);
    }
  }
  
}
