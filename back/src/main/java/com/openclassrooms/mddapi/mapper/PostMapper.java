package com.openclassrooms.mddapi.mapper;

import com.openclassrooms.mddapi.dto.PostDto;
import com.openclassrooms.mddapi.entity.Post;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

/** Conversion {@link Post} -> {@link PostDto}, générée par MapStruct à la compilation. */
@Mapper
public interface PostMapper {

    /**
     * Convertit un article ; l'auteur et le thème sont aplatis (nom de l'auteur, id et nom du thème).
     *
     * @param post article à convertir
     * @return le DTO de l'article
     */
    @Mapping(target = "authorUsername", source = "author.username")
    @Mapping(target = "topicId", source = "topic.id")
    @Mapping(target = "topicName", source = "topic.name")
    PostDto toDto(Post post);

    /**
     * Convertit une liste d'articles, dans le même ordre.
     *
     * @param posts articles à convertir
     * @return les DTO des articles
     */
    List<PostDto> toDtoList(List<Post> posts);
}
