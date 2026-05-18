package response;

import java.util.Map;

/**
 *
 * @author Rodrigo Tovar Vidal
 * @author Leonardo Flores Leyva
 * @author Ramón Valencia Hernández
 * @author Isaac Eduardo Guerrero Ayón
 */
public class AtributoFisicoResponse {
    
    private Map<String, Object> propiedades;

    public AtributoFisicoResponse() {}

    public AtributoFisicoResponse(Map<String, Object> propiedades) {
        this.propiedades = propiedades;
    }

    public Map<String, Object> getPropiedades() {
        return propiedades;
    }

    public void setPropiedades(Map<String, Object> propiedades) {
        this.propiedades = propiedades;
    }   
}