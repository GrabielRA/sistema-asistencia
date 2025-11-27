import { Empleado } from './empleado';

export interface Asistencia {
  id?: number;
  fecha: string;  // "2024-01-15"
  horaEntrada: string;  // "08:05:00"
  horaSalida: string;  // "17:30:00"
  estado: string;  // "PRESENTE", "TARDANZA", "AUSENTE"
  empleado: Empleado;
}