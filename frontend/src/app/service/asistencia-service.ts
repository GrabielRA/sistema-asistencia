import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Asistencia } from '../model/asistencia';

@Injectable({
  providedIn: 'root'
})
export class AsistenciaService {
  private apiUrl = 'http://localhost:8080/api/asistencias';

  constructor(private http: HttpClient) {}

  // Obtener todas las asistencias
  getAsistencias(): Observable<Asistencia[]> {
    return this.http.get<Asistencia[]>(this.apiUrl);
  }
  
    // Obtener asistencias de hoy
  getAsistenciasHoy(): Observable<Asistencia[]> {
    return this.http.get<Asistencia[]>(`${this.apiUrl}/hoy`);
  }


    // Obtener estadísticas de hoy
  getEstadisticasHoy(): Observable<string> {
    return this.http.get(`${this.apiUrl}/estadisticas/hoy`, { responseType: 'text' });
  }

    // Registrar entrada
  registrarEntrada(empleadoId: number): Observable<Asistencia> {
    return this.http.post<Asistencia>(`${this.apiUrl}/entrada/${empleadoId}`, {});
  }

    // Registrar salida
  registrarSalida(empleadoId: number): Observable<Asistencia> {
    return this.http.post<Asistencia>(`${this.apiUrl}/salida/${empleadoId}`, {});
  }

  // Obtener asistencias por empleado
  getAsistenciasPorEmpleado(empleadoId: number): Observable<Asistencia[]> {
    return this.http.get<Asistencia[]>(`${this.apiUrl}/empleado/${empleadoId}`);
  }

}