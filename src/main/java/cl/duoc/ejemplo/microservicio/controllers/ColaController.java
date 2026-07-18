package cl.duoc.ejemplo.microservicio.controllers;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

import cl.duoc.ejemplo.microservicio.config.RabbitMQConfig;
import cl.duoc.ejemplo.microservicio.messaging.GuiaEvento;
import cl.duoc.ejemplo.microservicio.messaging.GuiaQueueConsumer;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/guias/cola")
public class ColaController {

    private final GuiaQueueConsumer consumer;
    private final RabbitTemplate rabbitTemplate;

    public ColaController(
            GuiaQueueConsumer consumer,
            RabbitTemplate rabbitTemplate
    ) {
        this.consumer = consumer;
        this.rabbitTemplate = rabbitTemplate;
    }

    /**
     * Consume el siguiente mensaje disponible en la cola principal.
     */
    @PostMapping("/procesar")
    public ResponseEntity<Map<String, Object>> procesarSiguienteMensaje() {
        return ResponseEntity.ok(consumer.procesarSiguienteMensaje());
    }

    /**
     * Envía un evento inválido a la cola principal para comprobar
     * el funcionamiento de la cola de errores.
     */
    @PostMapping("/probar-error")
    public ResponseEntity<Map<String, Object>> probarColaError() {

        GuiaEvento eventoInvalido = new GuiaEvento();

        // Se omite intencionalmente el idGuia.
        eventoInvalido.setTipoOperacion("PRUEBA_ERROR");
        eventoInvalido.setUsuario("prueba-eft");
        eventoInvalido.setFechaEvento(LocalDateTime.now());

        rabbitTemplate.convertAndSend(
                RabbitMQConfig.GUIAS_EXCHANGE,
                RabbitMQConfig.GUIAS_ROUTING_KEY,
                eventoInvalido
        );

        Map<String, Object> respuesta = new LinkedHashMap<>();
        respuesta.put("enviado", true);
        respuesta.put(
                "mensaje",
                "Evento inválido enviado a la cola principal"
        );
        respuesta.put(
                "detalle",
                "El evento no contiene idGuia y será enviado a guias.error al procesarlo"
        );

        return ResponseEntity.ok(respuesta);
    }
}