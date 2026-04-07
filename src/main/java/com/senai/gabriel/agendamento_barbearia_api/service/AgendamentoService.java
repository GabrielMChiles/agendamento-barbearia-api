package com.senai.gabriel.agendamento_barbearia_api.service;

import com.senai.gabriel.agendamento_barbearia_api.dto.AgendamentoRequestDTO;
import com.senai.gabriel.agendamento_barbearia_api.dto.AgendamentoResponseDTO;
import com.senai.gabriel.agendamento_barbearia_api.entity.Agendamento;
import com.senai.gabriel.agendamento_barbearia_api.entity.Barbeiro;
import com.senai.gabriel.agendamento_barbearia_api.repository.AgendamentoRepository;
import com.senai.gabriel.agendamento_barbearia_api.repository.BarbeiroRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
public class AgendamentoService {

    private final AgendamentoRepository agendamentoRepository;
    private final BarbeiroRepository barbeiroRepository;

    public AgendamentoService(AgendamentoRepository agendamentoRepository, BarbeiroRepository barbeiroRepository) {
        this.agendamentoRepository = agendamentoRepository;
        this.barbeiroRepository = barbeiroRepository;
    }

    @Transactional
    public Agendamento cadastrarAgendamento(AgendamentoRequestDTO agendamentoDto){

        LocalDateTime inicio = agendamentoDto.dataHoraInicio();
        LocalDateTime fim = inicio.plusHours(1);

        // 1. Busca o barbeiro
        Barbeiro barbeiro = barbeiroRepository.findById(agendamentoDto.barbeiroId())
                .orElseThrow(() -> new RuntimeException("Barbeiro não encontrado."));

        // 2. Validação: Não agendar no passado
        if (inicio.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Não é permitido agendar em horários que já passaram.");
        }

        // 3. Validação: Expediente de Trabalho
        // Extraímos apenas a HORA do agendamento para comparar com a HORA do barbeiro
        LocalTime horaInicioAgendamento = inicio.toLocalTime();
        LocalTime horaFimAgendamento = fim.toLocalTime();

        if (horaInicioAgendamento.isBefore(barbeiro.getInicioExpediente()) ||
                horaFimAgendamento.isAfter(barbeiro.getFimExpediente())) {
            throw new IllegalArgumentException("O barbeiro " + barbeiro.getNome() +
                    " atende apenas das " + barbeiro.getInicioExpediente() +
                    " às " + barbeiro.getFimExpediente() + ".");
        }

        // 4. Validação: Conflito de horários com outros clientes
        boolean temConflito = agendamentoRepository.existeConflitoDeHorario(barbeiro.getId(), inicio, fim);
        if (temConflito) {
            throw new RuntimeException("O barbeiro já possui um agendamento neste horário.");
        }

        // 5. Salva o agendamento
        Agendamento agendamento = new Agendamento();
        agendamento.setBarbeiro(barbeiro);
        agendamento.setNomeCliente(agendamentoDto.nomeCliente());
        agendamento.setTelefone(agendamentoDto.telefoneCliente());
        agendamento.setDataHoraInicio(inicio);
        agendamento.setDataHoraFim(fim);

        return agendamentoRepository.save(agendamento);
    }

    @Transactional
    public Agendamento atualizarAgendamento(Long id, AgendamentoRequestDTO dto) {
        // 1. Busca o agendamento existente
        Agendamento agendamentoExistente = agendamentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agendamento não encontrado."));

        LocalDateTime inicio = dto.dataHoraInicio();
        LocalDateTime fim = inicio.plusHours(1);

        // 2. Validação: Passado
        if (inicio.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Não é permitido reagendar para horários no passado.");
        }

        // 3. Busca o barbeiro e valida o expediente
        Barbeiro barbeiro = barbeiroRepository.findById(dto.barbeiroId())
                .orElseThrow(() -> new RuntimeException("Barbeiro não encontrado."));

        if (inicio.toLocalTime().isBefore(barbeiro.getInicioExpediente()) ||
                fim.toLocalTime().isAfter(barbeiro.getFimExpediente())) {
            throw new IllegalArgumentException("Horário fora do expediente do barbeiro.");
        }

        // 4. Validação de Conflito
        boolean temConflito = agendamentoRepository.existeConflitoNaAtualizacao(barbeiro.getId(), inicio, fim, id);
        if (temConflito) {
            throw new RuntimeException("O barbeiro já possui outro agendamento neste horário.");
        }

        // 5. Atualiza os dados
        agendamentoExistente.setBarbeiro(barbeiro);
        agendamentoExistente.setNomeCliente(dto.nomeCliente());
        agendamentoExistente.setTelefone(dto.telefoneCliente());
        agendamentoExistente.setDataHoraInicio(inicio);
        agendamentoExistente.setDataHoraFim(fim);

        return agendamentoRepository.save(agendamentoExistente);
    }

    @Transactional
    public void cancelarAgendamento(Long id) {
        if (!agendamentoRepository.existsById(id)) {
            throw new RuntimeException("Agendamento não encontrado.");
        }
        agendamentoRepository.deleteById(id);
    }

    public List<AgendamentoResponseDTO> listarTodos() {
        return agendamentoRepository.findAll().stream()
                .map(agendamento -> new AgendamentoResponseDTO(
                        agendamento.getId(),
                        agendamento.getNomeCliente(),
                        agendamento.getTelefone(),
                        agendamento.getDataHoraInicio(),
                        agendamento.getDataHoraFim(),
                        agendamento.getBarbeiro().getNome())) // Pega só o nome do barbeiro
                .toList();
    }

}
