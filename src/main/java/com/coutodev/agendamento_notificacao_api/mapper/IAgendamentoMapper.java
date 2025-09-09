package com.coutodev.agendamento_notificacao_api.mapper;

import com.coutodev.agendamento_notificacao_api.domin.Agendamento;
import com.coutodev.agendamento_notificacao_api.dto.in.AgendamentoDto;
import com.coutodev.agendamento_notificacao_api.dto.out.AgendamentoDtoOut;
import org.mapstruct.Mapper;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING)
public interface IAgendamentoMapper {

    Agendamento paraEntity(AgendamentoDto agendamento);

    AgendamentoDtoOut paraOut (Agendamento agendamento);

}
