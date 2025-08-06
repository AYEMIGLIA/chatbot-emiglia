package com.chatbot.emiglia.services;


import com.chatbot.emiglia.entity.dtos.PsychologistDto;
import com.chatbot.emiglia.entity.mapper.PsychologistMapper;
import com.chatbot.emiglia.entity.Psychologist;
import com.chatbot.emiglia.repository.PsychoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PsychologistService {
   private final PsychoRepository psychoRepository;
   private final PsychologistMapper mapper;

    @Autowired
    public PsychologistService(PsychoRepository psychoRepository, PsychologistMapper mapper) {
        this.psychoRepository = psychoRepository;
        this.mapper = mapper;
    }
//funciones

    public List<PsychologistDto> getAllPsychologists(){
       return psychoRepository.findAll()
               .stream()
               .map(mapper::toDto)
               .collect(Collectors.toList());
    }

    public Optional<PsychologistDto> getPsychologistById(Long id){
       return psychoRepository.findById(id)
               .map(mapper::toDto);
    }

    public PsychologistDto savePsychologist (PsychologistDto dto){
        Psychologist entity = mapper.toEntity(dto);
        Psychologist saved = psychoRepository.save(entity);
        return mapper.toDto(saved);
    }

    public Optional<PsychologistDto> updatePsychologist(Long id, PsychologistDto dto) {
        return psychoRepository.findById(id).map(existing -> {
            Psychologist updatedEntity = mapper.toEntity(dto);
            updatedEntity.setId(id);
            Psychologist updated = psychoRepository.save(updatedEntity);
            return mapper.toDto(updated);
        });
    }

    public void deletePsychologist (Long id){
       psychoRepository.deleteById(id);
    }

    public void deleteAllPsychologist (){
        psychoRepository.deleteAll();
    }


}
