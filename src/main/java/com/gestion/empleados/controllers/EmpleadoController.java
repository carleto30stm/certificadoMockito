package com.gestion.empleados.controllers;

import com.gestion.empleados.model.DataEmpleado;
import com.gestion.empleados.model.Empleado;
import com.gestion.empleados.service.EmpleadoService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class EmpleadoController {
    @Autowired

    private EmpleadoService empleadoService;
    @GetMapping("/empleados")
    public List<Empleado> getAllEmpleados() {
        return empleadoService.getAllEmpleados();
    }

    @PostMapping("/empleados")
    public Empleado addEmpleado(@RequestBody Empleado empleado) {
        return empleadoService.addEmpleado(empleado);
    }


    @DeleteMapping("/empleados/{legajo}")
    public void deleteEmpleado(@PathVariable Long legajo) {
        empleadoService.deleteEmpleado(legajo);
    }


    @PutMapping("/empleados/{legajo}")
    @Transactional
    public ResponseEntity<Empleado> editarEmpleado (@PathVariable Long legajo, @RequestBody Empleado empleadoRequest) {
        Empleado empleadoExiste = empleadoService.getEmpleadoByLegajo(legajo);
        if ( empleadoExiste == null) {
            return ResponseEntity.notFound().build();
        }
        empleadoExiste.setNombreEmpleado(empleadoRequest.getNombreEmpleado());
        empleadoExiste.setApellidoEmpleado(empleadoRequest.getApellidoEmpleado());
        empleadoExiste.setCargo(empleadoRequest.getCargo());
        empleadoExiste.setSucursal(empleadoRequest.getSucursal());
        empleadoExiste.setAntiguedadAnios(empleadoRequest.getAntiguedadAnios());

        Empleado updateEmpleado = empleadoService.addEmpleado(empleadoExiste);
        return ResponseEntity.ok(updateEmpleado);
    }
}
