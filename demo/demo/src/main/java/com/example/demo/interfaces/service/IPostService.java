package com.example.demo.interfaces.service;

import com.example.demo.dto.PostDTO;
import com.example.demo.model.Post;

import java.util.List;

public interface IPostService {

    List<PostDTO> getAllPosts();
    PostDTO getPostById(Long id);
    List<PostDTO> getPostsByUser(String nickname);
    List<PostDTO> getPostBySearch(String search);
    Post savePost(Post post);

}
