package request;

/**
 *
 * @author Rodrigo Tovar Vidal
 * @author Leonardo Flores Leyva
 * @author Ramón Valencia Hernández
 * @author Isaac Eduardo Guerrero Ayón
 */
public class AntecedentesRequest {
    
    private Integer idDetalle;
    private String tipoDetalle;
    private String detalle;

    public AntecedentesRequest() {}

    public AntecedentesRequest(Integer idDetalle, String tipoDetalle, String detalle) {
        this.idDetalle = idDetalle;
        this.tipoDetalle = tipoDetalle;
        this.detalle = detalle;
    }

    public Integer getIdDetalle() {return idDetalle;}

    public void setIdDetalle(Integer idDetalle) {this.idDetalle = idDetalle;}

    public String getTipoDetalle() {return tipoDetalle;}

    public void setTipoDetalle(String tipoDetalle) {this.tipoDetalle = tipoDetalle;}

    public String getDetalle() {return detalle;}

    public void setDetalle(String detalle) {this.detalle = detalle;}    
}