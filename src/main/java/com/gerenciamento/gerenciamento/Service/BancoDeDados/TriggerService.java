package com.gerenciamento.gerenciamento.Service.BancoDeDados;

import org.springframework.stereotype.Service;

@Service
public class TriggerService {

    public String createTriggerGerarMedia() {
        return "Chamando método para gerar média";
    }

    public String createTriggerAtualiazarBoletim() {
        return "Chamando método atualizar boletim";
    }
}