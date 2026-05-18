package response;

import java.time.LocalDateTime;

/**
 *
 * @author Rodrigo Tovar Vidal
 * @author Leonardo Flores Leyva
 * @author Ramón Valencia Hernández
 * @author Isaac Eduardo Guerrero Ayón
 */
public class CrearCitaResponse {
    
    private String nombre;
    private LocalDateTime fechaCita;
    private LocalDateTime fechaCreacion;

    public CrearCitaResponse() {}

    public CrearCitaResponse(String nombre, LocalDateTime fechaCita, LocalDateTime fechaCreacion) {
        this.nombre = nombre;
        this.fechaCita = fechaCita;
        this.fechaCreacion = fechaCreacion;
    }

    public String getNombre() {return nombre;}

    public LocalDateTime getFechaCita() {return fechaCita;}

    public LocalDateTime getFechaCreacion() {return fechaCreacion;}

    public void setNombre(String nombre) {this.nombre = nombre;}

    public void setFechaCita(LocalDateTime fechaCita) {this.fechaCita = fechaCita;}

    public void setFechaCreacion(LocalDateTime fechaCreacion) {this.fechaCreacion = fechaCreacion;}
}