package com.chatbot.emiglia.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "lista_de_psicologos")
@Entity
public class Psychologist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (name = "nombre_completo")
    private String fullName;

    @Column (name = "email")
    private String email;

    @Column (name = "telefono")
    private String phone;

    @Column(name = "horarios")
    private String workingHours;

    @Column(name = "servicios")
    private String serviceDescription;

    @Lob
    @Column (name = "prompt")
    private String estylePrompt;

    @Enumerated(EnumType.STRING)
    @Column(name = "delivery_channel")
    private DeliveryChannel deliveryChannel;

    @Column(name = "personalidad_chatbot")
    private String chatbotPersonality;

}
