package com.openclassrooms.mddapi.mapper;

import com.openclassrooms.mddapi.dto.CommentDto;
import com.openclassrooms.mddapi.entity.Comment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

/** Conversion {@link Comment} -> {@link CommentDto}, générée par MapStruct à la compilation. */
@Mapper
public interface CommentMapper {

    /**
     * Convertit un commentaire ; le nom de l'auteur est lu dans {@code author.username}.
     *
     * @param comment commentaire à convertir
     * @return le DTO du commentaire
     */
    @Mapping(target = "authorUsername", source = "author.username")
    CommentDto toDto(Comment comment);

    /**
     * Convertit une liste de commentaires, dans le même ordre.
     *
     * @param comments commentaires à convertir
     * @return les DTO des commentaires
     */
    List<CommentDto> toDtoList(List<Comment> comments);
}
