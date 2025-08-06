package com.chatbot.emiglia.services;

import com.chatbot.emiglia.entity.dtos.AppointmentDto;

import com.chatbot.emiglia.entity.Appointment;
import com.chatbot.emiglia.entity.mapper.AppointmentMapper;
import com.chatbot.emiglia.repository.AppointmentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final AppointmentMapper mapper;

    @Autowired
    public AppointmentService(AppointmentRepository appointmentRepository, AppointmentMapper mapper) {
        this.appointmentRepository = appointmentRepository;
        this.mapper = mapper;
    }

    //METODOS

    public List<AppointmentDto> getAllAppointments() {
        return appointmentRepository.findAll()
                .stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    public Optional<AppointmentDto> getAppointmentById(Long id) {
        return appointmentRepository.findById(id)
                .map(mapper::toDto);
    }

    public AppointmentDto newAppointment(AppointmentDto dto) {
        Appointment entity = mapper.toEntity(dto);
        Appointment saved = appointmentRepository.save(entity);
        return mapper.toDto(saved);

    }

    public void deteleAppointment (Long id){
        appointmentRepository.deleteById(id);
    }


}
