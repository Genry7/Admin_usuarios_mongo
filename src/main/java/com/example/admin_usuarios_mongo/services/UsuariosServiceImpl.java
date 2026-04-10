package com.example.admin_usuarios_mongo.services;

import com.example.admin_usuarios_mongo.entities.Usuarios;
import com.example.admin_usuarios_mongo.repositories.UsuariosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuariosServiceImpl implements  UsuarioService{

    @Autowired
    UsuariosRepository usuariosRepository;
    @Override
    public boolean createUser(Usuarios usuarios) {
        try {
            this.usuariosRepository.insert(usuarios);
            return true;
        }catch (Exception ex) {
            return false;
        }
    }

    @Override
    public List<Usuarios> getAll() {
        return this.usuariosRepository.findAll();
    }

    @Override
    public Optional<Usuarios> findByEmail(String email) {
        return this.usuariosRepository.findById(email);
    }
}
