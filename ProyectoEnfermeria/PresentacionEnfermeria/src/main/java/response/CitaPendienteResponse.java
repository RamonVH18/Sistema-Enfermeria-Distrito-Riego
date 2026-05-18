package response;

import java.time.LocalDateTime;

/**
 *
 * @author Rodrigo Tovar Vidal
 * @author Leonardo Flores Leyva
 * @author Ramón Valencia Hernández
 * @author Isaac Eduardo Guerrero Ayón
 */
public class CitaPendienteResponse {

    private Integer idCita;
    private LocalDateTime fechaHora;
    private String motivo;
    private Integer idEmpleado;
    private String nombreEmpleado;

    public CitaPendienteResponse() {}

    public CitaPendienteResponse(
            Integer idCita, 
            LocalDateTime fechaHora, 
            String motivo, 
            Integer idEmpleado, 
            String nombreEmpleado
    ) {
        this.idCita = idCita;
        this.fechaHora = fechaHora;
        this.motivo = motivo;
        this.idEmpleado = idEmpleado;
        this.nombreEmpleado = nombreEmpleado;
    }

    public Integer getIdCita() {return idCita;}

    public void setIdCita(Integer idCita) {this.idCita = idCita;}

    public LocalDateTime getFechaHora() {return fechaHora;}

    public void setFechaHora(LocalDateTime fechaHora) {this.fechaHora = fechaHora;}

    public String getMotivo() {return motivo;}

    public void setMotivo(String motivo) {this.motivo = motivo;}

    public Integer getIdEmpleado() {return idEmpleado;}

    public void setIdEmpleado(Integer idEmpleado) {this.idEmpleado = idEmpleado;}

    public String getNombreEmpleado() {return nombreEmpleado;}

    public void setNombreEmpleado(String nombreEmpleado) {this.nombreEmpleado = nombreEmpleado;}
}