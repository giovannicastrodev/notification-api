package com.giovannicastrodev.notification_api.service;

import com.giovannicastrodev.notification_api.domain.Notificacao;
import com.giovannicastrodev.notification_api.domain.StatusNotificacao;
import com.giovannicastrodev.notification_api.repository.NotificacaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EnvioService {

    private final NotificacaoRepository notificacaoRepository;

    @Async // Executa em uma "thread" separada
    public void enviarParaFila(Notificacao notificacao) {
        try {
            System.out.println("Processando envio em segundo plano...");
            Thread.sleep(10000); // Espera 10 segundos para podermos ver no banco

            notificacao.setStatus(StatusNotificacao.ENVIADO);
            notificacaoRepository.save(notificacao);
            
            System.out.println("Enviado com sucesso!");
        } catch (InterruptedException e) {
            notificacao.setStatus(StatusNotificacao.FALHA);
            notificacaoRepository.save(notificacao);
        }
    }
    
}
