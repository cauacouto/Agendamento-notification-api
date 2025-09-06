package com.coutodev.agendamento_notificacao_api.repository;

import com.coutodev.agendamento_notificacao_api.domin.Agendamento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {
}
