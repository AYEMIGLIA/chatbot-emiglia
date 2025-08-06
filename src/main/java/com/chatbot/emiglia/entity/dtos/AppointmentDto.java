package com.chatbot.emiglia.entity.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AppointmentDto {

    @NotBlank
    private String fullName;

    @NotBlank
    @Email
    private String email;

    @Size(min = 9, max = 15)
    private String phone;

    @NotBlank
    private String workingHours;

    @Size(max = 500)
    private String serviceDescription;

}
