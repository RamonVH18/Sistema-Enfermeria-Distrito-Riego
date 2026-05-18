package response;

/**
 *
 * @author Rodrigo Tovar Vidal
 * @author Leonardo Flores Leyva
 * @author Ramón Valencia Hernández
 * @author Isaac Eduardo Guerrero Ayón
 */
public class AntecedenteResponse {
    
    private String nombreDetalle;
    private String especificacion;

    public AntecedenteResponse() {}

    public AntecedenteResponse(String nombreDetalle, String especificacion) {
        this.nombreDetalle = nombreDetalle;
        this.especificacion = especificacion;
    }

    public String getNombreDetalle() {return nombreDetalle;}

    public void setNombreDetalle(String nombreDetalle) {this.nombreDetalle = nombreDetalle;}

    public String getEspecificacion() {return especificacion;}

    public void setEspecificacion(String especificacion) {this.especificacion = especificacion;}   
}