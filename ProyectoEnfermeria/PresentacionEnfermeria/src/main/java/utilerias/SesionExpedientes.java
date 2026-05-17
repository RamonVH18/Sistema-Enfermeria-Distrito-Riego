package utilerias;

import controladores.RegistroAntecedentesController;
import java.util.Map;
import request.AgregarExpedienteRequest;
import request.AtributosFisicosRequest;

/**
 *
 * @author Ramon Valencia
 */
public class SesionExpedientes {
    
    private static SesionExpedientes sesion;
    private RegistroAntecedentesController antecedentes;
    
    private SesionExpedientes() {
    }
    
    public static SesionExpedientes getInstance() {
        if (sesion == null) {
            sesion = new SesionExpedientes();
        }
        return sesion;
    }
    
    public void inyectarControllerAntecedentes(RegistroAntecedentesController antecedentes) {
        this.antecedentes = antecedentes;
    }
    
    public AgregarExpedienteRequest construirExpediente (Map<String, AtributosFisicosRequest> atributos) {
        AgregarExpedienteRequest agregarExpediente = antecedentes.obtenerDatos();
        if (agregarExpediente == null) {
            return null;
        }
        agregarExpediente.setAtributos(atributos);
        return agregarExpediente;
    }
}