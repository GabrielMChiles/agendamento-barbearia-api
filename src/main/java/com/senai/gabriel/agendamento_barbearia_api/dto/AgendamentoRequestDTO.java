package com.senai.gabriel.agendamento_barbearia_api.dto;

import java.time.LocalDateTime;

// DTO para receber a requisição de agendamento do cliente
public record AgendamentoRequestDTO(
        Long barbeiroId,
        String nomeCliente,
        String telefoneCliente,
        LocalDateTime dataHoraInicio
) {
}