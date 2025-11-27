package com.rodriguez.semana14.model.service;

import java.util.List;
import java.util.Optional;

import com.rodriguez.semana14.model.entidad.Empleado;

public interface EmpleadoService {
    public List<Empleado> cargarEmpleados();

        // Obtener empleado por ID
    Optional<Empleado> obtenerEmpleadoPorId(Integer id);
    
    // Guardar empleado (crear o actualizar)
    Empleado guardarEmpleado(Empleado empleado);
    
    // Eliminar empleado por ID
    void eliminarEmpleado(Integer id);
    


}
