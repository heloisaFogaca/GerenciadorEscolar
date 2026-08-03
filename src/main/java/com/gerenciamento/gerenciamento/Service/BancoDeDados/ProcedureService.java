package com.gerenciamento.gerenciamento.Service.BancoDeDados;

import com.gerenciamento.gerenciamento.model.DisciplinaMediaDTO;
import com.gerenciamento.gerenciamento.repository.ProvaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
@RequiredArgsConstructor
public class ProcedureService {

    private final ProvaRepository provaRepository;

    public String createGerarMediaDisciplina() {
        return "Estou gerando a média da disciplina";
    }

    public Collection<DisciplinaMediaDTO> callGerarMediaDisciplina(int disciplinaId) {
        return provaRepository.buscarMediaPorDisciplina(disciplinaId);
    }


    public String criarGerarBoletimDisciplina() {
        return "Gerando boletim da disciplina";
    }


    public void gerarBoletimDisciplina(int turmaId, int disciplinaId, int alunoId) {

        // salvar boletim utilizando o BoletimRepository

    }

    public String criarTriggerGerarMediaBoletim() {
        return "Gerando média boletim";
    }
}