package com.gestion.empleados.controllers;

import com.gestion.empleados.dto.LoginDto;
import com.gestion.empleados.model.UserModel;
import com.gestion.empleados.service.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class UserLogin {
    @Autowired
    private UserServiceImpl service;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDto loginDto) {
        UserModel user = service.validateUser(loginDto.nombreUsuario(), loginDto.passwordUsuario());
        System.out.println("este es " + user);

        if (user != null) {
            return ResponseEntity.ok().body("Credenciales Correctos");
        } else {
            return ResponseEntity.badRequest().body("Usuario o contraseña incorrectos");
        }
    }

}
