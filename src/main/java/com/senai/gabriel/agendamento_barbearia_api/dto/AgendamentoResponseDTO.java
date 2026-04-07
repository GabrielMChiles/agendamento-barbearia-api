package com.senai.gabriel.agendamento_barbearia_api.dto;

import java.time.LocalDateTime;

public record AgendamentoResponseDTO(
        Long id,
        String nomeCliente,
        String telefoneCliente,
        LocalDateTime dataHoraInicio,
        LocalDateTime dataHoraFim,
        String nomeBarbeiro // Em vez de retornar o objeto Barbeiro inteiro, devolvemos só o nome!
) {
}