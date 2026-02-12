package com.giovannicastrodev.notification_api.domain;

import jakarta.persistence.Id;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import lombok.Data;
import java.time.LocalDateTime;

    @Entity //Indica que é uma table no banco
    @Table(name = "tb_notificacoes") //Define o nome da table
    @Data

public class Notificacao {

    @Id //Avisa que essa é a chave primária
    @GeneratedValue(strategy = GenerationType.AUTO) //Gera o número automaticamente

    long id;
    String emailDestinatario;
    String mensagem;
    LocalDateTime dataCriacao;

    @Enumerated(EnumType.STRING) //Por padrão o DB salva números, (0 -> EMAIL, 1 -> SMS), isso força ele a salvar o texto dos ENUMS
    TipoNotificacao tipo;
    @Enumerated(EnumType.STRING) //Por padrão o DB salva números, (0 -> EMAIL, 1 -> SMS), isso força ele a salvar o texto dos ENUMS
    StatusNotificacao status;

}