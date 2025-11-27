package com.rodriguez.semana14.model.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.rodriguez.semana14.model.entidad.Asistencia;
import com.rodriguez.semana14.model.entidad.Empleado;
import com.rodriguez.semana14.model.repository.AsistenciaRepository;
import com.rodriguez.semana14.model.repository.EmpleadoRepository;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor    //esto es de lombok
public class AsistenciaServiceImpl implements AsistenciaService {
private final AsistenciaRepository asistenciaRepository;
    private final EmpleadoRepository empleadoRepository;

    @Override
    public List<Asistencia> findAll() {
        return asistenciaRepository.findAll();
    }

    @Override
    public Optional<Asistencia> findById(Integer id) {
        return asistenciaRepository.findById(id);
    }

    @Override
    public Asistencia save(Asistencia asistencia) {
        return asistenciaRepository.save(asistencia);
    }

    @Override
    public void deleteById(Integer id) {
        asistenciaRepository.deleteById(id);
    }

    @Override
    public Asistencia registrarEntrada(Integer empleadoId) {
        // Verificar si el empleado existe
        Empleado empleado = empleadoRepository.findById(empleadoId)
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado"));
        
        // Verificar si ya registró entrada hoy
        if (empleadoYaRegistroHoy(empleadoId)) {
            throw new RuntimeException("El empleado ya registró entrada hoy");
        }
        
        // Calcular estado basado en la hora
        LocalTime horaActual = LocalTime.now();
        String estado = calcularEstado(horaActual);
        
        // Crear nueva asistencia
        Asistencia asistencia = new Asistencia();
        asistencia.setFecha(LocalDate.now());
        asistencia.setHoraEntrada(horaActual);
        asistencia.setEstado(estado);
        asistencia.setEmpleado(empleado);
        
        return asistenciaRepository.save(asistencia);
    }

    @Override
    public Asistencia registrarSalida(Integer empleadoId) {
        // Buscar la asistencia de hoy del empleado
        Asistencia asistencia = findAsistenciaHoyByEmpleado(empleadoId)
                .orElseThrow(() -> new RuntimeException("No se encontró registro de entrada para hoy"));
        
        // Verificar que no tenga ya hora de salida
        if (asistencia.getHoraSalida() != null) {
            throw new RuntimeException("El empleado ya registró salida hoy");
        }
        
        // Registrar hora de salida
        asistencia.setHoraSalida(LocalTime.now());
        
        return asistenciaRepository.save(asistencia);
    }

    @Override
    public List<Asistencia> findByEmpleado(Integer empleadoId) {
        Empleado empleado = empleadoRepository.findById(empleadoId)
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado"));
        return asistenciaRepository.findByEmpleado(empleado);
    }

    @Override
    public List<Asistencia> findByFecha(LocalDate fecha) {
        return asistenciaRepository.findByFecha(fecha);
    }

    @Override
    public List<Asistencia> findAsistenciasHoy() {
        return asistenciaRepository.findAsistenciasHoy();
    }

    @Override
    public String obtenerEstadisticasHoy() {
        List<Asistencia> asistenciasHoy = findAsistenciasHoy();
        long presentes = asistenciasHoy.stream().filter(a -> "PRESENTE".equals(a.getEstado())).count();
        long tardanzas = asistenciasHoy.stream().filter(a -> "TARDANZA".equals(a.getEstado())).count();
        long ausentes = asistenciasHoy.stream().filter(a -> "AUSENTE".equals(a.getEstado())).count();
        
        return String.format("Presentes: %d, Tardanzas: %d, Ausentes: %d", presentes, tardanzas, ausentes);
    }

    @Override
    public boolean empleadoYaRegistroHoy(Integer empleadoId) {
        return asistenciaRepository.existsByEmpleadoIdAndFechaHoy(empleadoId);
    }

    @Override
    public Optional<Asistencia> findAsistenciaHoyByEmpleado(Integer empleadoId) {
        Empleado empleado = empleadoRepository.findById(empleadoId)
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado"));
        return asistenciaRepository.findByEmpleadoAndFecha(empleado, LocalDate.now());
    }
    
    // Método privado para calcular el estado
    private String calcularEstado(LocalTime horaEntrada) {
        if (horaEntrada.isBefore(LocalTime.of(00,00))) {
            return "PRESENTE";
        } else {
            return "TARDANZA";
        }
    }

}
