package com.gestion.empleados.service;

import com.gestion.empleados.model.UserModel;

import java.util.List;

public interface UserService {
    UserModel validateUser( String nombreUsuario, String passwordUsuario );

}
