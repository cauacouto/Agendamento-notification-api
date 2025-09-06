package com.coutodev.agendamento_notificacao_api.domin;

import com.coutodev.agendamento_notificacao_api.enunm.StatusNotificacao;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class Agendamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String emailDestinatario;
    private String telefoneDestinatario;
    private LocalDateTime dataHoraEnvio;
    private LocalDateTime dataHoraAgendamento;
    private LocalDateTime dataHorModificacao;
    private String mensagem;
    private StatusNotificacao statusNotificacao;


    @PrePersist
    private void prePersist(){
        dataHoraAgendamento=LocalDateTime.now();
        statusNotificacao=StatusNotificacao.AGENDADO;
    }
}
