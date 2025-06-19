package com.example.demo.mapper;

import com.example.demo.dto.PostDTO;
import com.example.demo.model.Post;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface PostMapper {

    PostMapper INSTANCE = Mappers.getMapper(PostMapper.class);

    @Mapping(source = "idPost", target = "idPost")
    @Mapping(source = "userCreator", target = "userCreator")
    @Mapping(source = "tema", target = "tema")
    @Mapping(source = "titulo", target = "titulo")
    @Mapping(source = "contenido", target = "contenido")
    @Mapping(source = "datePost", target = "datePost")
    @Mapping(source = "imagen", target = "imagen")
    PostDTO postToPostDTO(Post post);

    @Mapping(source = "idPost", target = "idPost")
    @Mapping(source = "userCreator", target = "userCreator")
    @Mapping(source = "tema", target = "tema")
    @Mapping(source = "titulo", target = "titulo")
    @Mapping(source = "contenido", target = "contenido")
    @Mapping(source = "datePost", target = "datePost")
    @Mapping(source = "imagen", target = "imagen")
    PostDTO postDTOToPost(PostDTO postDTO);

}
