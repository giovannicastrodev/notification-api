package com.giovannicastrodev.notification_api.controller;
import com.giovannicastrodev.notification_api.dto.NotificacaoDTO;
import com.giovannicastrodev.notification_api.service.NotificacaoService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController //"Eu respondo requests HTTPs"
@RequestMapping("/notificacoes") //"Atendo neste endereço"
@RequiredArgsConstructor

public class NotificacaoController {
    private final NotificacaoService notificacaoService;

    @PostMapping
    public ResponseEntity<Void> enviarNotificacao(@RequestBody NotificacaoDTO dto){
        notificacaoService.agendarNotificacao(dto);
        return ResponseEntity.accepted().build();
    }
}