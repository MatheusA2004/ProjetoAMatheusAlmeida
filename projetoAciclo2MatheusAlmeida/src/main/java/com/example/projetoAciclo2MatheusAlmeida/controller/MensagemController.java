package com.example.projetoAciclo2MatheusAlmeida.controller;

import com.example.projetoAciclo2MatheusAlmeida.config.MQConfig;
import com.example.projetoAciclo2MatheusAlmeida.dto.MensagemDTO;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/mensagem")
public class MensagemController {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @PostMapping("/enviarmensagem")
    public String enviarMensagem(@RequestBody MensagemDTO mensagemDTO){
        rabbitTemplate.convertAndSend("provaMatheusAlmeida", mensagemDTO);

        return "Mensagem enviada!";
    }
}