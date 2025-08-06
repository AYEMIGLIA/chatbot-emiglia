package com.chatbot.emiglia.entity.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.io.Serializable;

@Data
public class PsychologistDto  {

    @NotBlank(message = "El nombre completo es obligatorio")
    private String fullName;

    @Email(message = "Email debe ser válido")
    @NotBlank(message = "El email es obligatorio")
    private String email;

    @NotBlank(message = "El teléfono es obligatorio")
    @Size(min = 9, max = 15, message = "El teléfono debe tener entre 9 y 15 caracteres")
    private String phone;

    @NotBlank(message = "El horario de trabajo es obligatorio")
    private String workingHours;

    @NotBlank(message = "La descripción del servicio es obligatoria")
    private String serviceDescription;

}
