package com.openclassrooms.mddapi.mapper;

import com.openclassrooms.mddapi.dto.TopicDto;
import com.openclassrooms.mddapi.entity.Topic;
import org.mapstruct.Mapper;

/**
 * Conversion {@link Topic} -> {@link TopicDto}, générée par MapStruct à la compilation.
 */
@Mapper
public interface TopicMapper {

    /**
     * Convertit un thème. {@code subscribed} ne vient pas du thème : il dépend de l'utilisateur connecté.
     *
     * @param topic      thème à convertir
     * @param subscribed {@code true} si l'utilisateur connecté suit ce thème
     * @return le DTO du thème
     */
    TopicDto toDto(Topic topic, boolean subscribed);
}
