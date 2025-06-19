package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "Usuario")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @Column(name = "auth0id", unique = true, nullable = false)
    private String auth0id;

    private String nombre;
    private String apellido;
    private String nickname;
    private String email;
    private String imagen_url;

    // Constructor vacío
    public Usuario() {
    }

    // Constructor completo
    public Usuario(Long userId, String auth0id, String nombre, String apellido, String nickname, String email, String imagen_url) {
        this.userId = userId;
        this.auth0id = auth0id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.nickname = nickname;
        this.email = email;
        this.imagen_url = imagen_url;
    }

    // Getters y Setters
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

    @Override
    public String toString() {
        return "Usuario{" +
                "userId=" + userId +
                ", auth0id='" + auth0id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", nickname='" + nickname + '\'' +
                ", email='" + email + '\'' +
                ", imagen_url='" + imagen_url + '\'' +
                '}';
    }
}