package com.coutodev.agendamento_notificacao_api.service;

import com.coutodev.agendamento_notificacao_api.repository.AgendamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class agendamentoService {

    @Autowired
    private AgendamentoRepository repository;
}
