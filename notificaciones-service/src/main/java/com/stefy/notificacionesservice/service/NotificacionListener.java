package com.stefy.notificacionesservice.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificacionListener {

    @KafkaListener(topics = "pedidos-topic", groupId = "grupo-examen")
    public void escuchar(String mensaje) {
        System.out.println("******************************************");
        System.out.println("MENSAJE DE KAFKA: " + mensaje);
        System.out.println("******************************************");
    }
}