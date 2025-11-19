package com.gestion.empleados.service;

import com.gestion.empleados.model.DataEmpleado;
import com.gestion.empleados.model.Empleado;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface EmpleadoService {
    List<Empleado> getAllEmpleados();
    Empleado addEmpleado(Empleado empleado);
    Empleado getEmpleadoByLegajo(Long legajo);
    void deleteEmpleado(Long legajo);


}
