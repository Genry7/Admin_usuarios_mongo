package com.example.admin_usuarios_mongo.repositories;

import com.example.admin_usuarios_mongo.entities.Usuarios;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UsuariosRepository extends MongoRepository<Usuarios,String> {
}
