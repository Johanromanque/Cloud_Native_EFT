package cl.duoc.ejemplo.microservicio.entities;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "GUIAS_PROCESADAS_MQ")
public class GuiaProcesadaMq {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ID_GUIA", nullable = false, length = 100)
    private String idGuia;

    @Column(name = "TIPO_OPERACION", nullable = false, length = 40)
    private String tipoOperacion;

    @Column(name = "TRANSPORTISTA", length = 150)
    private String transportista;

    @Column(name = "DESTINATARIO", length = 150)
    private String destinatario;

    @Column(name = "DIRECCION_DESTINO", length = 250)
    private String direccionDestino;

    @Column(name = "DESCRIPCION_CARGA", length = 500)
    private String descripcionCarga;

    @Column(name = "USUARIO_EVENTO", length = 120)
    private String usuario;

    @Column(name = "FECHA_GUIA")
    private LocalDate fechaGuia;

    @Column(name = "S3_KEY", length = 500)
    private String s3Key;

    @Column(name = "FECHA_EVENTO")
    private LocalDateTime fechaEvento;

    @Column(name = "FECHA_PROCESAMIENTO", nullable = false)
    private LocalDateTime fechaProcesamiento;

    public Long getId() { return id; }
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
    public LocalDateTime getFechaProcesamiento() { return fechaProcesamiento; }
    public void setFechaProcesamiento(LocalDateTime fechaProcesamiento) { this.fechaProcesamiento = fechaProcesamiento; }
}
