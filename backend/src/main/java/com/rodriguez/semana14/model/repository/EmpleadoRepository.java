package com.rodriguez.semana14.model.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.rodriguez.semana14.model.entidad.Empleado;

public interface EmpleadoRepository extends JpaRepository<Empleado, Integer>{

}
