package com.gerenciamento.gerenciamento.repository;

import com.gerenciamento.gerenciamento.model.DisciplinaMediaDTO;
import com.gerenciamento.gerenciamento.model.Prova;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProvaRepository extends JpaRepository<Prova, Integer> {

    @Query("""
        SELECT new com.gerenciamento.gerenciamento.model.DisciplinaMediaDTO(
            a.id,
            a.nome,
            AVG(p.nota),
            t.id
        )
        FROM Prova p
        JOIN p.aluno a
        JOIN a.turma t
        WHERE p.disciplina.id = :disciplinaId
        GROUP BY a.id, a.nome, t.id
    """)
    List<DisciplinaMediaDTO> buscarMediaPorDisciplina(
            @Param("disciplinaId") Integer disciplinaId);

}