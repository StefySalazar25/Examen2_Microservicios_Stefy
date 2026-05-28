package com.stefy.pedidosservice.controller;

import com.stefy.pedidosservice.model.Pedido;
import com.stefy.pedidosservice.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    @Autowired
    private PedidoRepository repository;

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @PostMapping
    public Pedido crearPedido(@RequestBody Pedido pedido) {
        // Guarda en la base de datos
        Pedido nuevoPedido = repository.save(pedido);

        // Envía el mensaje a Kafka
        String mensaje = "Pedido #" + nuevoPedido.getId() + " para Cliente " + nuevoPedido.getClienteId();
        kafkaTemplate.send("pedidos-topic", mensaje);

        return nuevoPedido;
    }
}