package com.giovannicastrodev.notification_api.service;

import com.giovannicastrodev.notification_api.domain.Notificacao;
import com.giovannicastrodev.notification_api.domain.StatusNotificacao;
import com.giovannicastrodev.notification_api.dto.NotificacaoDTO;
import com.giovannicastrodev.notification_api.repository.NotificacaoRepository;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NotificacaoService {

    private final NotificacaoRepository notificacaoRepository;
    private final EnvioService envioService;

    public void agendarNotificacao(NotificacaoDTO dto) {
        Notificacao novaNotificacao = new Notificacao();
        novaNotificacao.setEmailDestinatario(dto.emailDestinatario());
        novaNotificacao.setMensagem(dto.mensagem());
        novaNotificacao.setTipo(dto.tipo());
        novaNotificacao.setStatus(StatusNotificacao.PENDENTE);
        novaNotificacao.setDataCriacao(LocalDateTime.now());

        // Salva e guarda o objeto que o banco retornou (com ID preenchido)
        Notificacao salva = notificacaoRepository.save(novaNotificacao);
        
        // CHAMA O PROCESSO ASSÍNCRONO
        envioService.enviarParaFila(salva); 
    }
}