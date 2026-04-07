package com.senai.gabriel.agendamento_barbearia_api.dto;

import java.time.LocalTime;

public record BarbeiroRequestDTO (String nome, String telefone, LocalTime inicioExpediente, LocalTime fimExpediente){
}
