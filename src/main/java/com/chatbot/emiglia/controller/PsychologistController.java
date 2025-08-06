package com.chatbot.emiglia.controller;

import com.chatbot.emiglia.entity.dtos.PsychologistDto;
import com.chatbot.emiglia.services.PsychologistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/psychologists")
public class PsychologistController {
    private final PsychologistService services;

    @Autowired
    public PsychologistController(PsychologistService services) {
        this.services = services;
    }

    @GetMapping("/all")
    public List<PsychologistDto> getAllPsychologists(){
        return services.getAllPsychologists();
    }

    @GetMapping ("/psychologist/{id}")
    public ResponseEntity<PsychologistDto> getPsychologistById(@PathVariable Long id){
        return services.getPsychologistById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    //METODO PARA CREAR Y GUARDAR
    @PutMapping("/update/{id}")
    public ResponseEntity<PsychologistDto> updatePsychologist (@PathVariable Long id, @RequestBody PsychologistDto dto){
        return services.updatePsychologist(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/save")
    public ResponseEntity<PsychologistDto> savePsychologist (@RequestBody PsychologistDto dto){
        PsychologistDto saved = services.savePsychologist(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }


    //METODO PARA BORRAR
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deletePsychologist (@PathVariable Long id){
        services.deletePsychologist(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/deleteAll")
    public ResponseEntity<Void> deleteAllPsychologists() {
        services.deleteAllPsychologist();
        return ResponseEntity.noContent().build();
    }

}
