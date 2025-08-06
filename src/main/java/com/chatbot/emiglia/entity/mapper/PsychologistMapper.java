package com.chatbot.emiglia.entity.mapper;

import com.chatbot.emiglia.entity.dtos.PsychologistDto;
import com.chatbot.emiglia.entity.Psychologist;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PsychologistMapper {

    PsychologistDto toDto (Psychologist psychologist);
    Psychologist toEntity (PsychologistDto psychologistDto);
}
