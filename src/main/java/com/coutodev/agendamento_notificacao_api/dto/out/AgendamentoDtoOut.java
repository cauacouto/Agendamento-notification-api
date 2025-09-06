package com.coutodev.agendamento_notificacao_api.dto.out;

import com.coutodev.agendamento_notificacao_api.enunm.StatusNotificacao;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public record agendamentoDto(Long id , String emailDestinatario,
                             String telefoneDestinatario,
                             String mensagem,
                             @JsonFormat(shape = JsonFormat.Shape.STRING,pattern = "dd-MM-yyyy HH:mm:SS")
                             LocalDateTime dataHoraEnvio, StatusNotificacao statusNotificacao) {
}
