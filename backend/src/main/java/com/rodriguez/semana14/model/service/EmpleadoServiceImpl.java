package com.rodriguez.semana14.model.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.rodriguez.semana14.model.entidad.Empleado;
import com.rodriguez.semana14.model.repository.EmpleadoRepository;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor    //esto es de lombok
public class EmpleadoServiceImpl implements EmpleadoService
{

    //ya no es necesario el wired
    private final EmpleadoRepository empleadoRepository;


    @Override
    public List<Empleado> cargarEmpleados() {
        return empleadoRepository.findAll();
    }

    
     @Override
    public Optional<Empleado> obtenerEmpleadoPorId(Integer id) {
        return empleadoRepository.findById(id);
    }

    @Override
    public Empleado guardarEmpleado(Empleado empleado) {
        return empleadoRepository.save(empleado);
    }

    @Override
    public void eliminarEmpleado(Integer id) {
        empleadoRepository.deleteById(id);
    }


}
