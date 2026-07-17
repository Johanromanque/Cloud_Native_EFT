package cl.duoc.ejemplo.microservicio.messaging;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class GuiaEvento {
    private String idGuia;
    private String tipoOperacion;
    private String transportista;
    private String destinatario;
    private String direccionDestino;
    private String descripcionCarga;
    private String usuario;
    private LocalDate fechaGuia;
    private String s3Key;
    private LocalDateTime fechaEvento;

    public GuiaEvento() {
    }

    public String getIdGuia() { return idGuia; }
    public void setIdGuia(String idGuia) { this.idGuia = idGuia; }
    public String getTipoOperacion() { return tipoOperacion; }
    public void setTipoOperacion(String tipoOperacion) { this.tipoOperacion = tipoOperacion; }
    public String getTransportista() { return transportista; }
    public void setTransportista(String transportista) { this.transportista = transportista; }
    public String getDestinatario() { return destinatario; }
    public void setDestinatario(String destinatario) { this.destinatario = destinatario; }
    public String getDireccionDestino() { return direccionDestino; }
    public void setDireccionDestino(String direccionDestino) { this.direccionDestino = direccionDestino; }
    public String getDescripcionCarga() { return descripcionCarga; }
    public void setDescripcionCarga(String descripcionCarga) { this.descripcionCarga = descripcionCarga; }
    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
    public LocalDate getFechaGuia() { return fechaGuia; }
    public void setFechaGuia(LocalDate fechaGuia) { this.fechaGuia = fechaGuia; }
    public String getS3Key() { return s3Key; }
    public void setS3Key(String s3Key) { this.s3Key = s3Key; }
    public LocalDateTime getFechaEvento() { return fechaEvento; }
    public void setFechaEvento(LocalDateTime fechaEvento) { this.fechaEvento = fechaEvento; }
}
