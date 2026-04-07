package com.senai.gabriel.agendamento_barbearia_api.service;

import com.senai.gabriel.agendamento_barbearia_api.dto.BarbeiroRequestDTO;
import com.senai.gabriel.agendamento_barbearia_api.dto.BarbeiroResponseDTO;
import com.senai.gabriel.agendamento_barbearia_api.entity.Barbeiro;
import com.senai.gabriel.agendamento_barbearia_api.repository.BarbeiroRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BarbeiroService {

    private final BarbeiroRepository barbeiroRepository;

    public BarbeiroService(BarbeiroRepository barbeiroRepository) {
        this.barbeiroRepository = barbeiroRepository;
    }

    @Transactional
    public Barbeiro cadastrarBarbeiro(BarbeiroRequestDTO barbeiroDto){

        // Cria o novo objeto
        Barbeiro novoBarbeiro = new Barbeiro();
        novoBarbeiro.setNome(barbeiroDto.nome());
        novoBarbeiro.setTelefone(barbeiroDto.telefone());
        novoBarbeiro.setInicioExpediente(barbeiroDto.inicioExpediente());
        novoBarbeiro.setFimExpediente(barbeiroDto.fimExpediente());

        return barbeiroRepository.save(novoBarbeiro);
    }

    @Transactional
    public Barbeiro atualizarBarbeiro(Long id, BarbeiroRequestDTO dto) {
        Barbeiro barbeiroExistente = barbeiroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Barbeiro não encontrado."));

        // Atualiza os campos com os dados do DTO
        barbeiroExistente.setNome(dto.nome());
        barbeiroExistente.setTelefone(dto.telefone());
        barbeiroExistente.setInicioExpediente(dto.inicioExpediente());
        barbeiroExistente.setFimExpediente(dto.fimExpediente());

        return barbeiroRepository.save(barbeiroExistente);
    }

    @Transactional
    public void removerBarbeiro(Long id) {
        if (!barbeiroRepository.existsById(id)) {
            throw new RuntimeException("Barbeiro não encontrado.");
        }

        // O correto seria primeiro verificar se ele tem agendamentos ou usar deleção em cascata.
        barbeiroRepository.deleteById(id);
    }

    public BarbeiroResponseDTO buscarPorId(Long id) {
        Barbeiro barbeiro = barbeiroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Barbeiro não encontrado."));
        return new BarbeiroResponseDTO(barbeiro.getId(), barbeiro.getNome(), barbeiro.getTelefone(), barbeiro.getInicioExpediente(),
                barbeiro.getFimExpediente());
    }

    public List<BarbeiroResponseDTO> listarTodos() {
        return barbeiroRepository.findAll().stream()
                .map(barbeiro -> new BarbeiroResponseDTO(
                        barbeiro.getId(),
                        barbeiro.getNome(),
                        barbeiro.getTelefone(),
                        barbeiro.getInicioExpediente(),
                        barbeiro.getFimExpediente()))
                .toList();
    }
}