package com.rodriguez.semana14.model.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.rodriguez.semana14.model.entidad.Asistencia;
import com.rodriguez.semana14.model.entidad.Empleado;

public interface AsistenciaRepository extends JpaRepository<Asistencia,Integer>{

    // Buscar asistencias por empleado
    List<Asistencia> findByEmpleado(Empleado empleado);
    
    // Buscar asistencias por fecha
    List<Asistencia> findByFecha(LocalDate fecha);
    
    // Buscar asistencias por empleado y fecha
    Optional<Asistencia> findByEmpleadoAndFecha(Empleado empleado, LocalDate fecha);
    
    // Buscar asistencias de hoy
    @Query("SELECT a FROM Asistencia a WHERE a.fecha = CURRENT_DATE")
    List<Asistencia> findAsistenciasHoy();
    
    // Buscar asistencias por rango de fechas
    @Query("SELECT a FROM Asistencia a WHERE a.fecha BETWEEN :startDate AND :endDate")
    List<Asistencia> findByFechaBetween(@Param("startDate") LocalDate startDate, 
                                    @Param("endDate") LocalDate endDate);
    
    // Contar asistencias por estado en una fecha específica
    @Query("SELECT COUNT(a) FROM Asistencia a WHERE a.fecha = :fecha AND a.estado = :estado")
    Long countByFechaAndEstado(@Param("fecha") LocalDate fecha, 
        @Param("estado") String estado);
    
    // Verificar si un empleado ya tiene registro hoy
    @Query("SELECT CASE WHEN COUNT(a) > 0 THEN true ELSE false END FROM Asistencia a WHERE a.empleado.id = :empleadoId AND a.fecha = CURRENT_DATE")
    boolean existsByEmpleadoIdAndFechaHoy(@Param("empleadoId") Integer empleadoId);
}
