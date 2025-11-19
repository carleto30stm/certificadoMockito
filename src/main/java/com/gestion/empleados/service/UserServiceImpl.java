package com.gestion.empleados.service;

import com.gestion.empleados.model.UserModel;
import com.gestion.empleados.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository repository;

    @Override
    public UserModel validateUser( String nombreUsuario, String passwordUsuario ) {
        return repository.findByNombreUsuarioAndPasswordUsuario(nombreUsuario, passwordUsuario);
    }
}
