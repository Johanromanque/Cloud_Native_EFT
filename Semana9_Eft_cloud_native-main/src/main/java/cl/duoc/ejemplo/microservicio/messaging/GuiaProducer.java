package cl.duoc.ejemplo.microservicio.messaging;

import cl.duoc.ejemplo.microservicio.config.RabbitMQConfig;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class GuiaProducer {

    private final RabbitTemplate rabbitTemplate;

    public GuiaProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void enviar(GuiaEvento evento) {
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.GUIAS_EXCHANGE,
                RabbitMQConfig.GUIAS_ROUTING_KEY,
                evento
        );
    }
}
