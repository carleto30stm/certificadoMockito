package com.gestion.empleados.service;

import com.gestion.empleados.model.DataEmpleado;
import com.gestion.empleados.model.Empleado;
import com.gestion.empleados.repository.EmpleadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpleadoServiceImpl implements EmpleadoService {
    @Autowired
    private EmpleadoRepository empleadoRepository;

    public List<Empleado> getAllEmpleados() {
        return empleadoRepository.findAll();
    }

    public Empleado addEmpleado(Empleado empleado) {
        return empleadoRepository.save(empleado);
    }
    public Empleado getEmpleadoByLegajo(Long legajo) {
        return empleadoRepository.findByLegajo(legajo);
    }

    public void deleteEmpleado(Long legajo) {
        empleadoRepository.deleteById(legajo);
    }


}
