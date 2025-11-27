package com.rodriguez.semana14.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rodriguez.semana14.model.entidad.Empleado;
import com.rodriguez.semana14.model.service.EmpleadoService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/empleados")
@RequiredArgsConstructor            
@CrossOrigin(origins ="http://localhost:4200")
public class EmpleadoController {

    private final EmpleadoService empleadoService;

   // ✅ MANTÉN ESTOS IGUAL - YA FUNCIONAN
@GetMapping
public ResponseEntity<List<Empleado>> cargar(){
    return ResponseEntity.ok(empleadoService.cargarEmpleados());
}

@GetMapping("/{id}")
public ResponseEntity<Empleado> getEmpleadoById(@PathVariable Integer id) {
    return empleadoService.obtenerEmpleadoPorId(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
}

// 🔧 CORREGIR ESTOS 3 MÉTODOS:

@PostMapping
public ResponseEntity<Empleado> createEmpleado(@RequestBody Empleado empleado) {
    try {
        System.out.println("📝 Creando empleado: " + empleado.getNombre());
        Empleado empleadoGuardado = empleadoService.guardarEmpleado(empleado);
        return ResponseEntity.ok(empleadoGuardado);
    } catch (Exception e) {
        System.out.println("❌ Error creando empleado: " + e.getMessage());
        return ResponseEntity.badRequest().build();
    }
}

@PutMapping("/{id}")
public ResponseEntity<Empleado> updateEmpleado(@PathVariable Integer id, @RequestBody Empleado empleadoActualizado) {
    try {
        // Verificar que existe
        if (!empleadoService.obtenerEmpleadoPorId(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        empleadoActualizado.setId(id);
        Empleado empleadoGuardado = empleadoService.guardarEmpleado(empleadoActualizado);
        return ResponseEntity.ok(empleadoGuardado);
    } catch (Exception e) {
        System.out.println("❌ Error actualizando empleado: " + e.getMessage());
        return ResponseEntity.badRequest().build();
    }
}

@DeleteMapping("/{id}")
public ResponseEntity<Void> deleteEmpleado(@PathVariable Integer id) {
    try {
        // Verificar que existe
        if (!empleadoService.obtenerEmpleadoPorId(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        empleadoService.eliminarEmpleado(id);
        return ResponseEntity.noContent().build();
    } catch (Exception e) {
        System.out.println("❌ Error eliminando empleado: " + e.getMessage());
        return ResponseEntity.badRequest().build();
    }
}
}