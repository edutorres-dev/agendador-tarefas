package com.javanauta.agendadortarefas.business.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.javanauta.agendadortarefas.infrastructure.enums.StatusNotificacaoEnum;

import java.time.LocalDateTime;

public record TarefasDTORecord(
        // Identificador da tarefa.
        String id,

        // Nome da tarefa cadastrada.
        String nomeTarefa,

        // Descrição detalhada da tarefa.
        String descricao,

        // Data e hora em que a tarefa foi criada.
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss")
        LocalDateTime dataCriacao,

        // Define o formato da data ao enviar ou receber o JSON.
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss")
        LocalDateTime dataEvento,

        // E-mail do usuário responsável pela tarefa.
        String emailUsuario,

      // Data e hora da última alteração da tarefa.
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss")
        LocalDateTime dataAlteracao,

    // Define o status atual da notificação da tarefa.
    StatusNotificacaoEnum statusNotificacaoEnum) {
}
