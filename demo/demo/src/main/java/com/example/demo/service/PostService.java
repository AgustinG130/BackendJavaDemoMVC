package com.example.demo.service;

import com.example.demo.dto.PostDTO;
import com.example.demo.interfaces.service.IPostService;
import com.example.demo.mapper.PostMapper;
import com.example.demo.model.Post;
import com.example.demo.model.Usuario;
import com.example.demo.repository.PostRepository;
import com.example.demo.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PostService implements IPostService {
    @Autowired
    private PostRepository postRepository;

    private static final PostMapper postMapper = PostMapper.INSTANCE;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<PostDTO> getAllPosts() {
        List<Post> posts = postRepository.findAll();
        return posts.stream().map(postMapper::postToPostDTO).toList();
    }

    public PostDTO getPostById(Long id) {
        Post post = postRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Post no encontrado"));
        return postMapper.postToPostDTO(post);
    }

    public List<PostDTO> getPostsByUser(String nickname) {
        List<Post> posts = postRepository.findByUserCreator_Nickname(nickname);
        if (posts.isEmpty()) {
            throw new IllegalArgumentException("No se encontraron posts para el usuario con nickname: " + nickname);
        }

        return posts.stream().map(postMapper::postToPostDTO).toList();
    }

    public List<PostDTO> getPostBySearch(String search) {
        List<Post> posts = postRepository.findByTemaContainingIgnoreCase(search);
        return posts.stream().map(postMapper::postToPostDTO).toList();
    }

    public Post savePost(Post post) {
        String auth0id = post.getUserCreator().getAuth0id();

        // Verificar si auth0id es null
        if (auth0id == null) {
            throw new IllegalArgumentException("El auth0id del usuario es nulo.");
        }

        // Buscar usuario usando auth0id
        Optional<Usuario> usuarioOptional = usuarioRepository.findByAuth0id(auth0id);

        if (usuarioOptional.isPresent()) {
            Usuario usuario = usuarioOptional.get();

            // Verificar si userId no es null
            if (usuario.getUserId() == null) {
                throw new IllegalStateException("El userId del usuario es nulo.");
            }

            post.setUserCreator(usuario); // Asigno el usuario al post
            return postRepository.save(post); // Guardar el post
        } else {
            throw new IllegalArgumentException("Usuario no encontrado.");
        }
    }
}