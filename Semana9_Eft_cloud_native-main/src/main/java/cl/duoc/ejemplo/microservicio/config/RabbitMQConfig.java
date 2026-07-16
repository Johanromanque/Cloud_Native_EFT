package cl.duoc.ejemplo.microservicio.config;

import java.util.Map;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String GUIAS_EXCHANGE = "guias.exchange";
    public static final String GUIAS_QUEUE = "guias.procesamiento";
    public static final String GUIAS_ROUTING_KEY = "guias.procesar";

    public static final String GUIAS_DLX = "guias.dlx";
    public static final String GUIAS_ERROR_QUEUE = "guias.error";
    public static final String GUIAS_ERROR_ROUTING_KEY = "guias.error";

    @Bean
    DirectExchange guiasExchange() {
        return new DirectExchange(GUIAS_EXCHANGE, true, false);
    }

    @Bean
    Queue guiasQueue() {
        return QueueBuilder.durable(GUIAS_QUEUE)
                .withArguments(Map.of(
                        "x-dead-letter-exchange", GUIAS_DLX,
                        "x-dead-letter-routing-key", GUIAS_ERROR_ROUTING_KEY
                ))
                .build();
    }

    @Bean
    Binding guiasBinding() {
        return BindingBuilder.bind(guiasQueue())
                .to(guiasExchange())
                .with(GUIAS_ROUTING_KEY);
    }

    @Bean
    DirectExchange guiasDeadLetterExchange() {
        return new DirectExchange(GUIAS_DLX, true, false);
    }

    @Bean
    Queue guiasErrorQueue() {
        return QueueBuilder.durable(GUIAS_ERROR_QUEUE).build();
    }

    @Bean
    Binding guiasErrorBinding() {
        return BindingBuilder.bind(guiasErrorQueue())
                .to(guiasDeadLetterExchange())
                .with(GUIAS_ERROR_ROUTING_KEY);
    }

    @Bean
    Jackson2JsonMessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    RabbitTemplate rabbitTemplate(
            ConnectionFactory connectionFactory,
            Jackson2JsonMessageConverter converter
    ) {
        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(converter);
        template.setMandatory(true);
        return template;
    }
}
