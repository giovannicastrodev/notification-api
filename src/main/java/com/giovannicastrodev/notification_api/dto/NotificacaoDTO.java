package com.giovannicastrodev.notification_api.dto;

import com.giovannicastrodev.notification_api.domain.TipoNotificacao;

public record NotificacaoDTO(String emailDestinatario, String mensagem, TipoNotificacao tipo) {
    
}
