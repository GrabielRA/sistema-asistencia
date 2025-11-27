package com.rodriguez.semana14.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rodriguez.semana14.model.entidad.Asistencia;
import com.rodriguez.semana14.model.service.AsistenciaService;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/asistencias")
@RequiredArgsConstructor            
@CrossOrigin(origins ="http://localhost:4200")
public class AsistenciaController {

     private final AsistenciaService asistenciaService;

    // Obtener todas las asistencias
    @GetMapping
    public List<Asistencia> getAllAsistencias() {
        return asistenciaService.findAll();
    }

    // Obtener asistencia por ID
    @GetMapping("/{id}")
    public ResponseEntity<Asistencia> getAsistenciaById(@PathVariable Integer id) {
        return asistenciaService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Registrar entrada de un empleado
    @PostMapping("/entrada/{empleadoId}")
    public ResponseEntity<?> registrarEntrada(@PathVariable Integer empleadoId) {
        try {
            Asistencia asistencia = asistenciaService.registrarEntrada(empleadoId);
            return ResponseEntity.ok(asistencia);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // Registrar salida de un empleado
    @PostMapping("/salida/{empleadoId}")
    public ResponseEntity<?> registrarSalida(@PathVariable Integer empleadoId) {
        try {
            Asistencia asistencia = asistenciaService.registrarSalida(empleadoId);
            return ResponseEntity.ok(asistencia);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // Obtener asistencias por empleado
    @GetMapping("/empleado/{empleadoId}")
    public List<Asistencia> getAsistenciasPorEmpleado(@PathVariable Integer empleadoId) {
        return asistenciaService.findByEmpleado(empleadoId);
    }

    // Obtener asistencias por fecha
    @GetMapping("/fecha/{fecha}")
    public List<Asistencia> getAsistenciasPorFecha(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {
        return asistenciaService.findByFecha(fecha);
    }

    // Obtener asistencias de hoy
    @GetMapping("/hoy")
    public List<Asistencia> getAsistenciasHoy() {
        return asistenciaService.findAsistenciasHoy();
    }

    // Obtener estadísticas de hoy
    @GetMapping("/estadisticas/hoy")
    public ResponseEntity<String> getEstadisticasHoy() {
        try {
            String estadisticas = asistenciaService.obtenerEstadisticasHoy();
            return ResponseEntity.ok(estadisticas);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error al obtener estadísticas: " + e.getMessage());
        }
    }

    // Verificar si empleado ya registró hoy
    @GetMapping("/verificar/{empleadoId}")
    public ResponseEntity<Map<String, Boolean>> verificarRegistroHoy(@PathVariable Integer empleadoId) {
        boolean yaRegistro = asistenciaService.empleadoYaRegistroHoy(empleadoId);
        return ResponseEntity.ok(Map.of("yaRegistro", yaRegistro));
    }

    // Obtener asistencia de hoy de un empleado específico
    @GetMapping("/hoy/empleado/{empleadoId}")
    public ResponseEntity<?> getAsistenciaHoyEmpleado(@PathVariable Integer empleadoId) {
        try {
            return asistenciaService.findAsistenciaHoyByEmpleado(empleadoId)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // Crear asistencia manualmente (para admin)
    @PostMapping
    public Asistencia createAsistencia(@RequestBody Asistencia asistencia) {
        return asistenciaService.save(asistencia);
    }

    // Actualizar asistencia
    @PutMapping("/{id}")
    public ResponseEntity<Asistencia> updateAsistencia(@PathVariable Integer id, @RequestBody Asistencia asistencia) {
        if (!asistenciaService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        asistencia.setId(id);
        return ResponseEntity.ok(asistenciaService.save(asistencia));
    }

    // Eliminar asistencia
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAsistencia(@PathVariable Integer id) {
        if (!asistenciaService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        asistenciaService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
