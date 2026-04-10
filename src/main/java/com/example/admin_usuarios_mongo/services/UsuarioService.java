package com.example.admin_usuarios_mongo.services;

import com.example.admin_usuarios_mongo.entities.Usuarios;

import java.util.List;
import java.util.Optional;

public interface UsuarioService {
    boolean createUser(Usuarios usuarios);
    List<Usuarios> getAll();
    Optional<Usuarios> findByEmail(String email);
}
