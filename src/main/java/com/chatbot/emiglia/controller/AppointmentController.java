package com.chatbot.emiglia.controller;

import com.chatbot.emiglia.entity.dtos.AppointmentDto;
import com.chatbot.emiglia.services.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointment")
public class AppointmentController {

    private final AppointmentService service;

    @Autowired
    public AppointmentController(AppointmentService service) {
        this.service = service;
    }

    @GetMapping
    public List<AppointmentDto> getAllAppointments() {
        return service.getAllAppointments();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AppointmentDto> getAppintmentById(@PathVariable Long id) {
        return service.getAppointmentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("new")
    public ResponseEntity<AppointmentDto> newAppointment(@RequestBody AppointmentDto dto) {
        AppointmentDto saved = service.newAppointment(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<AppointmentDto> deleteAppontment(@PathVariable Long id, @RequestBody AppointmentDto dto) {
        service.deteleAppointment(id);
        return ResponseEntity.noContent().build();
    }
}

