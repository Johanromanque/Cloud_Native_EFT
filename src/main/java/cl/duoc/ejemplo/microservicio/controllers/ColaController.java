package cl.duoc.ejemplo.microservicio.controllers;

import java.util.Map;

import cl.duoc.ejemplo.microservicio.messaging.GuiaQueueConsumer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/guias/cola")
public class ColaController {

    private final GuiaQueueConsumer consumer;

    public ColaController(GuiaQueueConsumer consumer) {
        this.consumer = consumer;
    }

    @PostMapping("/procesar")
    public ResponseEntity<Map<String, Object>> procesarSiguienteMensaje() {
        return ResponseEntity.ok(consumer.procesarSiguienteMensaje());
    }
}
