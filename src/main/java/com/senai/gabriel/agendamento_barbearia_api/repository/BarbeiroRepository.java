package com.senai.gabriel.agendamento_barbearia_api.repository;

import com.senai.gabriel.agendamento_barbearia_api.entity.Barbeiro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BarbeiroRepository extends JpaRepository<Barbeiro, Long> {



}
