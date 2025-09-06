package com.coutodev.agendamento_notificacao_api.dto.in;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public record agendamentoDto(String emailDestinatario,
                             String telefoneDestinatario,
                             String mensagem,
                             @JsonFormat(shape = JsonFormat.Shape.STRING,pattern = "dd-MM-yyyy HH:mm:SS")
                             LocalDateTime dataHoraEnvio) {
}
