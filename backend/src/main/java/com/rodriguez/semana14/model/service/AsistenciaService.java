package com.rodriguez.semana14.model.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import com.rodriguez.semana14.model.entidad.Asistencia;

public interface AsistenciaService {
 // Obtener todas las asistencias
    List<Asistencia> findAll();
    
    // Buscar por ID
    Optional<Asistencia> findById(Integer id);
    
    // Guardar/Actualizar asistencia
    Asistencia save(Asistencia asistencia);
    
    // Eliminar asistencia
    void deleteById(Integer id);
    
    // ===== MÉTODOS ESPECÍFICOS DEL NEGOCIO =====
    
    // Registrar entrada de un empleado
    Asistencia registrarEntrada(Integer empleadoId);
    
    // Registrar salida de un empleado
    Asistencia registrarSalida(Integer empleadoId);
    
    // Obtener asistencias por empleado
    List<Asistencia> findByEmpleado(Integer empleadoId);
    
    // Obtener asistencias por fecha
    List<Asistencia> findByFecha(LocalDate fecha);
    
    // Obtener asistencias de hoy
    List<Asistencia> findAsistenciasHoy();
    
    // Obtener estadísticas del día
    String obtenerEstadisticasHoy();
    
    // Verificar si un empleado ya registró entrada hoy
    boolean empleadoYaRegistroHoy(Integer empleadoId);
    
    // Obtener asistencia de hoy de un empleado específico
    Optional<Asistencia> findAsistenciaHoyByEmpleado(Integer empleadoId);
}
