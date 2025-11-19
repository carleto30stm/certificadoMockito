package com.gestion.empleados.repository;

import com.gestion.empleados.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository  extends JpaRepository<UserModel, Long> {
    UserModel findByNombreUsuarioAndPasswordUsuario(String nombreUsuario, String passwordUsuario);
    UserModel findByNombreUsuario(String nombreUsuario);
}
