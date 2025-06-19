package com.example.demo.controller;

import com.example.demo.dto.PostDTO;
import com.example.demo.model.Post;
import com.example.demo.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/posts")
public class PostController {

    @Autowired
    private PostService postService;

    // Obtener todos los posts
    @GetMapping
    public List<PostDTO> obtenerPosts() {
        return postService.getAllPosts();
    }

    // Obtener un post por ID
    @GetMapping("/{id}")
    public ResponseEntity<PostDTO> obtenerPostPorId(@PathVariable Long id) {
        try {
            PostDTO post = postService.getPostById(id);
            return ResponseEntity.ok(post);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    // Obtener posts por usuario
    @GetMapping("/search/user/{nickname}")
    public ResponseEntity<List<PostDTO>> obtenerPostsPorUsuario(@PathVariable String nickname) {
        try {
            List<PostDTO> posts = postService.getPostsByUser(nickname);
            return ResponseEntity.ok(posts);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    @GetMapping("/search/{search}")
    public ResponseEntity<List<PostDTO>> obtenerPostPorBusqueda(@PathVariable String search) {
        List<PostDTO> posts = postService.getPostBySearch(search);
        if (posts.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(posts);
    }

    // Crear un nuevo post
    @PostMapping
    public ResponseEntity<Post> crearPost(@RequestBody Post post) {
        try {
            Post postGuardado = postService.savePost(post);
            return ResponseEntity.ok(postGuardado);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(null); // Error 400 si ocurre un error
        }
    }
}