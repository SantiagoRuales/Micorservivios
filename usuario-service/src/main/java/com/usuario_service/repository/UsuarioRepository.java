package com.usuario_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.usuario_service.entities.Usuario;

public interface  UsuarioRepository extends JpaRepository<Usuario, Integer> {
    
}
