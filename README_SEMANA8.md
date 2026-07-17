# Semana 8 - Sistema asíncrono de guías de despacho

## Componentes agregados

- Exchange `guias.exchange`.
- Cola principal durable `guias.procesamiento`.
- Dead Letter Exchange `guias.dlx`.
- Cola de errores durable `guias.error`.
- Productor Java `GuiaProducer`.
- Consumidor Java `GuiaQueueConsumer`.
- Endpoint `POST /api/guias/cola/procesar`.
- Tabla Oracle `GUIAS_PROCESADAS_MQ` mediante Spring Data JPA.
- RabbitMQ desplegable con Docker Compose.

## Flujo

1. Crear, actualizar, subir o eliminar una guía publica un evento en RabbitMQ.
2. El evento queda almacenado en `guias.procesamiento`.
3. El endpoint `POST /api/guias/cola/procesar` toma el siguiente mensaje.
4. El mensaje se guarda en `GUIAS_PROCESADAS_MQ`.
5. Si falla la validación o persistencia, el mensaje se publica en `guias.error`.

## Ejecución local

```bash
docker compose up -d rabbitmq
mvn spring-boot:run
```

Panel RabbitMQ: `http://localhost:15672`

- Usuario: `admin`
- Contraseña: `admin123`

## Variables para Oracle Cloud

```text
DB_URL=jdbc:oracle:thin:@plataformaatp_high?TNS_ADMIN=/app/wallet
DB_USERNAME=ADMIN
DB_PASSWORD=...
DB_DRIVER=oracle.jdbc.OracleDriver
JPA_DDL_AUTO=update
```

El wallet debe montarse dentro del contenedor y la URL debe apuntar a esa carpeta.

## Pruebas principales

```http
POST /api/guias
POST /api/guias/{idGuia}/subir-s3
PUT /api/guias/{idGuia}
DELETE /api/guias/{idGuia}
GET /api/guias?transportista=Pedro_Cuevas&fecha=2026-07-10
GET /api/guias/{idGuia}/descargar
POST /api/guias/cola/procesar
```
