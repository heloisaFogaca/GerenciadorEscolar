package com.gerenciamento.gerenciamento;

import com.gerenciamento.gerenciamento.Service.BancoDeDados.ProcedureService;
import com.gerenciamento.gerenciamento.Service.BancoDeDados.TriggerService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@RequiredArgsConstructor
public class GerenciamentoApplication implements CommandLineRunner {

    private final ProcedureService procedureService;
    private final TriggerService triggerService;

    public static void main(String[] args) {
        SpringApplication.run(GerenciamentoApplication.class, args);
    }

    @Override
    public void run(String... args) {

        System.out.println(procedureService.criarGerarBoletimDisciplina());
        System.out.println(procedureService.createGerarMediaDisciplina());

        procedureService.callGerarMediaDisciplina(1);

        System.out.println(triggerService.createTriggerGerarMedia());
        System.out.println(triggerService.createTriggerAtualiazarBoletim());
    }
}