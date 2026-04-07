package com.senai.gabriel.agendamento_barbearia_api.dto;

import java.time.LocalTime;

public record BarbeiroResponseDTO (Long id, String nome, String telefone, LocalTime inicioExpediente, LocalTime fimExpediente){
}
