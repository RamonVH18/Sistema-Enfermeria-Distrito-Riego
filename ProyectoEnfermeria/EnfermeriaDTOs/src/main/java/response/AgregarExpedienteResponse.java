package response;

/**
 *
 * @author Rodrigo Tovar Vidal
 * @author Leonardo Flores Leyva
 * @author Ramón Valencia Hernández
 * @author Isaac Eduardo Guerrero Ayón
 */
public class AgregarExpedienteResponse {

    private Integer idExpediente;

    public AgregarExpedienteResponse() {}

    public AgregarExpedienteResponse(Integer idExpediente) {
        this.idExpediente = idExpediente;
    }

    public Integer getIdExpediente() {return idExpediente;}

    public void setIdExpediente(Integer idExpediente) {this.idExpediente = idExpediente;}    
}