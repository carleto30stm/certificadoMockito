package com.gestion.empleados.repository;

import com.gestion.empleados.model.DataEmpleado;
import com.gestion.empleados.model.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpleadoRepository extends JpaRepository <Empleado, Long>{
    Empleado findByLegajo(Long legajo);
}
