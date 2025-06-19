package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Post")
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPost;

    @Column(nullable = false, length = 255)
    private String contenido;

    @Column(nullable = false, length = 255)
    private String tema;

    @Column(nullable = false, length = 255)
    private String titulo;

    @ManyToOne
    @JoinColumn(name = "user_creator_id", referencedColumnName = "userId")
    private Usuario userCreator;

    private LocalDate datePost = LocalDate.now(); // Inicializar con la fecha actual

    @Column(nullable = true, length = 255)
    private String imagen;

    public Post() {
    }

    public Post(Long idPost, String contenido, Usuario userCreator, String imagen, String titulo) {
        this.idPost = idPost;
        this.contenido = contenido;
        this.userCreator = userCreator;
        this.imagen = imagen;
        this.datePost = LocalDate.now(); // Inicializar con la fecha actual
        this.titulo = titulo;
    }

    // Getters y Setters
    public Long getIdPost() {
        return idPost;
    }

    public void setIdPost(Long idPost) {
        this.idPost = idPost;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }


    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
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

    @Override
    public String toString() {
        return "Post{" +
                "idPost=" + idPost +
                ", tema='" + tema + '\'' +
                ", titulo='" + titulo + '\'' +
                ", contenido='" + contenido + '\'' +
                ", userCreator=" + userCreator +
                ", datePost=" + datePost +
                ", imagen='" + imagen + '\'' +
                '}';
    }
}