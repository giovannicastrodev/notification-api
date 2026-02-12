package com.giovannicastrodev.notification_api.repository;

import com.giovannicastrodev.notification_api.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificacaoRepository extends JpaRepository<Notificacao, Long>{
    
}
