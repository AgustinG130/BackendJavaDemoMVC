package com.example.demo.dto;

import com.example.demo.model.Usuario;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PostDTO {

    private Long idPost;

    private String contenido;

    private String tema;

    private String titulo;

    private Usuario userCreator;

    private LocalDate datePost = LocalDate.now();

    private String imagen;

    public PostDTO() {
    }

    public PostDTO(Long idPost, String contenido, String tema, String titulo, Usuario userCreator, LocalDate datePost, String imagen) {
        this.idPost = idPost;
        this.contenido = contenido;
        this.tema = tema;
        this.titulo = titulo;
        this.userCreator = userCreator;
        this.datePost = datePost;
        this.imagen = imagen;
    }

    public Long getIdPost() {
        return idPost;
    }

    public void setIdPost(Long idPost) {
        this.idPost = idPost;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Usuario getUserCreator() {
        return userCreator;
    }

    public void setUserCreator(Usuario userCreator) {
        this.userCreator = userCreator;
    }

    public LocalDate getDatePost() {
        return datePost;
    }

    public void setDatePost(LocalDate datePost) {
        this.datePost = datePost;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

}
