package com.example.demo.mapper;

import com.example.demo.dto.UsuarioDTO;
import com.example.demo.model.Usuario;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UsuarioMapper {

    UsuarioMapper INSTANCE = Mappers.getMapper(UsuarioMapper.class);

    @Mapping(source = "nombre", target = "nombre")
    @Mapping(source = "apellido", target = "apellido")
    @Mapping(source = "nickname", target = "nickname")
    @Mapping(source = "userId", target = "userId")
    @Mapping(source = "email", target = "email")
    @Mapping(source = "auth0id", target = "auth0id")
    @Mapping(source = "imagen_url", target = "imagen_url")
    UsuarioDTO usuarioToUsuarioDTO(Usuario usuario);

    @Mapping(source = "nombre", target = "nombre")
    @Mapping(source = "apellido", target = "apellido")
    @Mapping(source = "nickname", target = "nickname")
    @Mapping(source = "userId", target = "userId")
    @Mapping(source = "email", target = "email")
    @Mapping(source = "auth0id", target = "auth0id")
    @Mapping(source = "imagen_url", target = "imagen_url")
    Usuario UsuarioDTOTousuario(UsuarioDTO usuarioDTO);

}
