package com.chatbot.emiglia.entity.mapper;

import com.chatbot.emiglia.entity.dtos.AppointmentDto;
import com.chatbot.emiglia.entity.Appointment;
import org.mapstruct.Mapper;

@Mapper(componentModel = "Spring")
public interface AppointmentMapper {
    AppointmentDto toDto (Appointment appointment);
    Appointment toEntity (AppointmentDto appointmentDto);
}
