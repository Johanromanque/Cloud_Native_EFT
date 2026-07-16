package cl.duoc.ejemplo.microservicio.messaging;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

import cl.duoc.ejemplo.microservicio.config.RabbitMQConfig;
import cl.duoc.ejemplo.microservicio.entities.GuiaProcesadaMq;
import cl.duoc.ejemplo.microservicio.repositories.GuiaProcesadaMqRepository;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class GuiaQueueConsumer {

    private final RabbitTemplate rabbitTemplate;
    private final GuiaProcesadaMqRepository repository;

    public GuiaQueueConsumer(
            RabbitTemplate rabbitTemplate,
            GuiaProcesadaMqRepository repository
    ) {
        this.rabbitTemplate = rabbitTemplate;
        this.repository = repository;
    }

    @Transactional
    public Map<String, Object> procesarSiguienteMensaje() {
        Object recibido = rabbitTemplate.receiveAndConvert(RabbitMQConfig.GUIAS_QUEUE, 3000);

        if (recibido == null) {
            return Map.of(
                    "procesado", false,
                    "mensaje", "La cola principal no contiene mensajes"
            );
        }

        if (!(recibido instanceof GuiaEvento evento)) {
            enviarAColaError(recibido, "Formato de mensaje no reconocido");
            return Map.of(
                    "procesado", false,
                    "mensaje", "Mensaje enviado a la cola de errores por formato inválido"
            );
        }

        try {
            validar(evento);
            GuiaProcesadaMq guardada = repository.save(mapear(evento));

            Map<String, Object> respuesta = new LinkedHashMap<>();
            respuesta.put("procesado", true);
            respuesta.put("idRegistroOracle", guardada.getId());
            respuesta.put("idGuia", evento.getIdGuia());
            respuesta.put("tipoOperacion", evento.getTipoOperacion());
            respuesta.put("mensaje", "Mensaje consumido y guardado en Oracle");
            return respuesta;
        } catch (RuntimeException ex) {
            enviarAColaError(evento, ex.getMessage());
            return Map.of(
                    "procesado", false,
                    "idGuia", evento.getIdGuia() == null ? "sin-id" : evento.getIdGuia(),
                    "mensaje", "No se pudo guardar; mensaje enviado a guias.error",
                    "error", ex.getMessage() == null ? ex.getClass().getSimpleName() : ex.getMessage()
            );
        }
    }

    private GuiaProcesadaMq mapear(GuiaEvento evento) {
        GuiaProcesadaMq entidad = new GuiaProcesadaMq();
        entidad.setIdGuia(evento.getIdGuia());
        entidad.setTipoOperacion(evento.getTipoOperacion());
        entidad.setTransportista(evento.getTransportista());
        entidad.setDestinatario(evento.getDestinatario());
        entidad.setDireccionDestino(evento.getDireccionDestino());
        entidad.setDescripcionCarga(evento.getDescripcionCarga());
        entidad.setUsuario(evento.getUsuario());
        entidad.setFechaGuia(evento.getFechaGuia());
        entidad.setS3Key(evento.getS3Key());
        entidad.setFechaEvento(evento.getFechaEvento());
        entidad.setFechaProcesamiento(LocalDateTime.now());
        return entidad;
    }

    private void validar(GuiaEvento evento) {
        if (evento.getIdGuia() == null || evento.getIdGuia().isBlank()) {
            throw new IllegalArgumentException("El evento no contiene idGuia");
        }
        if (evento.getTipoOperacion() == null || evento.getTipoOperacion().isBlank()) {
            throw new IllegalArgumentException("El evento no contiene tipoOperacion");
        }
    }

    private void enviarAColaError(Object mensajeOriginal, String motivo) {
        Map<String, Object> error = new LinkedHashMap<>();
        error.put("fechaError", LocalDateTime.now().toString());
        error.put("motivo", motivo == null ? "Error no especificado" : motivo);
        error.put("mensajeOriginal", mensajeOriginal);

        rabbitTemplate.convertAndSend(
                RabbitMQConfig.GUIAS_DLX,
                RabbitMQConfig.GUIAS_ERROR_ROUTING_KEY,
                error
        );
    }
}
