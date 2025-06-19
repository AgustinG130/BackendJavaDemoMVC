package com.example.demo.interfaces.service;

import com.example.demo.dto.UsuarioDTO;
import com.example.demo.model.Usuario;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface IUsuarioService {

    List<UsuarioDTO> getAllUsuarios();
    UsuarioDTO getUsuarioById(Long id);
    Usuario saveUsuario(Usuario usuario);
    ResponseEntity<Usuario> getUsuarioByAuth0id(String auth0id);
}
