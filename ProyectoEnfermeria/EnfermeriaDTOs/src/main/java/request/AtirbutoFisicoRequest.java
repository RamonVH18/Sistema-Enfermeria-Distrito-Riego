package request;

import java.util.Map;

/**
 *
 * @author Rodrigo Tovar Vidal
 * @author Leonardo Flores Leyva
 * @author Ramón Valencia Hernández
 * @author Isaac Eduardo Guerrero Ayón
 */
public class AtirbutoFisicoRequest {
    
    private Integer idDetalle;
    
    private Map<String, Object> propiedades;

    public AtirbutoFisicoRequest() {}

    public AtirbutoFisicoRequest(Integer idDetalle, Map<String, Object> propiedades) {
        this.idDetalle = idDetalle;
        this.propiedades = propiedades;
    }

    public Integer getIdDetalle() {return idDetalle;}

    public void setIdDetalle(Integer idDetalle) {this.idDetalle = idDetalle;}

    public Map<String, Object> getPropiedades() {return propiedades;}

    public void setPropiedades(Map<String, Object> propiedades) {
        this.propiedades = propiedades;
    }    
}