package com.example.demo.dto;

public class UsuarioDTO {

    private Long userId;
    private String auth0id;
    private String nombre;
    private String apellido;
    private String nickname;
    private String email;
    private String imagen_url;

    public UsuarioDTO() {
    }

    public UsuarioDTO(Long userId, String auth0id, String nombre, String apellido, String nickname, String email, String imagen_url) {
        this.userId = userId;
        this.auth0id = auth0id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.nickname = nickname;
        this.email = email;
        this.imagen_url = imagen_url;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getAuth0id() {
        return auth0id;
    }

    public void setAuth0id(String auth0id) {
        this.auth0id = auth0id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getImagen_url() {
        return imagen_url;
    }

    public void setImagen_url(String imagen_url) {
        this.imagen_url = imagen_url;
    }


}
