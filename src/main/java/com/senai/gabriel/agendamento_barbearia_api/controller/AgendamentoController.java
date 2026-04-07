package com.senai.gabriel.agendamento_barbearia_api.controller;

import com.senai.gabriel.agendamento_barbearia_api.dto.AgendamentoRequestDTO;
import com.senai.gabriel.agendamento_barbearia_api.dto.AgendamentoResponseDTO;
import com.senai.gabriel.agendamento_barbearia_api.dto.BarbeiroRequestDTO;
import com.senai.gabriel.agendamento_barbearia_api.entity.Agendamento;
import com.senai.gabriel.agendamento_barbearia_api.entity.Barbeiro;
import com.senai.gabriel.agendamento_barbearia_api.service.AgendamentoService;
import com.senai.gabriel.agendamento_barbearia_api.service.BarbeiroService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/agendamentos")
public class AgendamentoController {

    private final AgendamentoService agendamentoService;
    private final BarbeiroService barbeiroService;

    public AgendamentoController(AgendamentoService agendamentoService, BarbeiroService barbeiroService) {
        this.agendamentoService = agendamentoService;
        this.barbeiroService = barbeiroService;
    }

    @PostMapping
    public ResponseEntity<Agendamento> cadastrar(@RequestBody AgendamentoRequestDTO dto) {
        Agendamento agendamentoSalvo = agendamentoService.cadastrarAgendamento(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(agendamentoSalvo);
    }

    @GetMapping
    public ResponseEntity<List<AgendamentoResponseDTO>> listarTodos() {
        return ResponseEntity.ok(agendamentoService.listarTodos());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Agendamento> atualizar(@PathVariable Long id, @RequestBody AgendamentoRequestDTO dto) {
        Agendamento agendamentoAtualizado = agendamentoService.atualizarAgendamento(id, dto);
        return ResponseEntity.ok(agendamentoAtualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelar(@PathVariable Long id) {
        agendamentoService.cancelarAgendamento(id);
        return ResponseEntity.noContent().build();
    }
}