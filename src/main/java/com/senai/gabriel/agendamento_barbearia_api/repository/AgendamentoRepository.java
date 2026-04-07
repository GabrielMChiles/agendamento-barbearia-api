package com.senai.gabriel.agendamento_barbearia_api.repository;

import com.senai.gabriel.agendamento_barbearia_api.entity.Agendamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {


    @Query("SELECT COUNT(a) > 0 FROM Agendamento a WHERE a.barbeiro.id = :barbeiroId " +
            "AND a.dataHoraInicio < :fim " +
            "AND a.dataHoraFim > :inicio")
    boolean existeConflitoDeHorario(@Param("barbeiroId") Long barbeiroId,
                                    @Param("inicio") LocalDateTime inicio,
                                    @Param("fim") LocalDateTime fim);

    @Query("SELECT COUNT(a) > 0 FROM Agendamento a WHERE a.barbeiro.id = :barbeiroId " +
            "AND a.id <> :agendamentoId " + // Ignora o agendamento atual!
            "AND a.dataHoraInicio < :fim " +
            "AND a.dataHoraFim > :inicio")
    boolean existeConflitoNaAtualizacao(@Param("barbeiroId") Long barbeiroId,
                                        @Param("inicio") LocalDateTime inicio,
                                        @Param("fim") LocalDateTime fim,
                                        @Param("agendamentoId") Long agendamentoId);
}
