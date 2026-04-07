package com.senai.gabriel.agendamento_barbearia_api.controller;

import com.senai.gabriel.agendamento_barbearia_api.dto.BarbeiroRequestDTO;
import com.senai.gabriel.agendamento_barbearia_api.dto.BarbeiroResponseDTO;
import com.senai.gabriel.agendamento_barbearia_api.entity.Barbeiro;
import com.senai.gabriel.agendamento_barbearia_api.service.BarbeiroService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/barbeiros")
public class BarbeiroController {

    private final BarbeiroService barbeiroService;

    public BarbeiroController(BarbeiroService barbeiroService) {
        this.barbeiroService = barbeiroService;
    }

    @PostMapping
    public ResponseEntity<Barbeiro> cadastrar(@RequestBody BarbeiroRequestDTO dto) {
        Barbeiro barbeiroSalvo = barbeiroService.cadastrarBarbeiro(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(barbeiroSalvo);
    }

    @GetMapping
    public ResponseEntity<List<BarbeiroResponseDTO>> listarTodos() {
        return ResponseEntity.ok(barbeiroService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BarbeiroResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(barbeiroService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Barbeiro> atualizar(@PathVariable Long id, @RequestBody BarbeiroRequestDTO dto) {
        Barbeiro barbeiroAtualizado = barbeiroService.atualizarBarbeiro(id, dto);
        return ResponseEntity.ok(barbeiroAtualizado); // Retorna 200 OK com os novos dados
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        barbeiroService.removerBarbeiro(id);
        return ResponseEntity.noContent().build(); // Retorna 204 No Content (padrão absoluto para Delete com sucesso)
    }
}