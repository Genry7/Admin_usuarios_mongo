package com.example.admin_usuarios_mongo.controllers;

import com.example.admin_usuarios_mongo.entities.Usuarios;
import com.example.admin_usuarios_mongo.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/usuarios")
    public ResponseEntity<?> getAll(){
        try{
            List<Usuarios> usuarios = this.usuarioService.getAll();
            return ResponseEntity.ok(usuarios);

            }catch(Exception ex){
                return ResponseEntity.internalServerError().build();
            }
        }
    }
    @PostMapping("/usuarios")
    public ResponseEntity<?> createUser(@RequestBody Usuarios usuarios){

        return null;
    }
    @GetMapping("/usuarios/{email}")
    public ResponseEntity<?>findByEmail(@PathVariable String email){
        return null;
    }
}
