package com.senai.gabriel.agendamento_barbearia_api.entity;

import jakarta.persistence.*;

import java.time.LocalTime;

@Entity
@Table(name = "TB_BARBEIROS")
public class Barbeiro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private String telefone;

    @Column(nullable = false)
    private LocalTime inicioExpediente;

    @Column(nullable = false)
    private LocalTime fimExpediente;

    public Barbeiro() {
    }

    public Barbeiro(Long id, String nome, String telefone, LocalTime inicioExpediente, LocalTime fimExpediente) {
        this.id = id;
        this.nome = nome;
        this.telefone = telefone;
        this.inicioExpediente = inicioExpediente;
        this.fimExpediente = fimExpediente;
    }

    public LocalTime getInicioExpediente() {
        return inicioExpediente;
    }

    public void setInicioExpediente(LocalTime inicioExpediente) {
        this.inicioExpediente = inicioExpediente;
    }

    public LocalTime getFimExpediente() {
        return fimExpediente;
    }

    public void setFimExpediente(LocalTime fimExpediente) {
        this.fimExpediente = fimExpediente;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
