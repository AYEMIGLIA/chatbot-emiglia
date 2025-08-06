package com.chatbot.emiglia.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "citas")
@Entity
public class Appointment {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_psicologo", nullable = false)
    private Psychologist psychologist;

    @Column(name = "nombre_paciente", nullable = false)
    private String patientName;

    @Column(name = "motivo")
    private String reason;

    @Column(name = "fecha_hora_propuesta", nullable = false)
    private LocalDateTime proposedDateTime;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_de_cita", nullable = false)
    private AppointmentStatus appointmentStatus;
}
