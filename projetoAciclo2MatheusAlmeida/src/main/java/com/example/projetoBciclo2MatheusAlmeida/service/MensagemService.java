package com.example.projetoBciclo2MatheusAlmeida.service;

import com.example.projetoBciclo2MatheusAlmeida.dto.MensagemDTO;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

@Service
public class MensagemService{

    private RabbitTemplate rabbitTemplate;

    @RabbitListener(queues = "provaMatheusAlmeida")
    public void lerLetraA(MensagemDTO mensagemDTO) {

        String texto = mensagemDTO.getTexto();

        int totalA = 0;
        for (char c : texto.toCharArray()) {
            if (c == 'A' || c == 'a') {
                totalA++;
            }
        }

        System.out.println(">>> PROJETO B RECEBEU: " + texto);
        System.out.println(">>> TOTAL DE LETRAS 'A': " + totalA);
    }
}
