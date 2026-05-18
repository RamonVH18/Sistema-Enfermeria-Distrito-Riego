package request;

import java.util.List;
import java.util.Map;

/**
 *
 * @author Rodrigo Tovar Vidal
 * @author Leonardo Flores Leyva
 * @author Ramón Valencia Hernández
 * @author Isaac Eduardo Guerrero Ayón
 */
public class AgregarExpedienteRequest {
    
    private Integer idEmpleado;
    private String nss;
    private String tipoSangre;
    private List<AntecedentesRequest> antecedentes;
    private Map<String, AtributosFisicosRequest> atributos;

    public AgregarExpedienteRequest() {}

    public AgregarExpedienteRequest(
            Integer idEmpleado, 
            String nss, 
            String TipoSangre, 
            List<AntecedentesRequest> antecedentes, 
            Map<String, AtributosFisicosRequest> atributos
    ) {
        this.idEmpleado = idEmpleado;
        this.nss = nss;
        this.tipoSangre = TipoSangre;
        this.antecedentes = antecedentes;
        this.atributos = atributos;
    }
    
    public Integer getIdEmpleado() {return idEmpleado;}

    public void setIdEmpleado(Integer idEmpleado) {this.idEmpleado = idEmpleado;}

    public String getNss() {return nss;}

    public void setNss(String nss) {this.nss = nss;}

    public String getTipoSangre() {return tipoSangre;}

    public void setTipoSangre(String TipoSangre) {this.tipoSangre = TipoSangre;}

    public List<AntecedentesRequest> getAntecedentes() {return antecedentes;}

    public void setAntecedentes(List<AntecedentesRequest> antecedentes) {this.antecedentes = antecedentes;}

    public Map<String, AtributosFisicosRequest> getAtributos() {return atributos;}

    public void setAtributos(Map<String, AtributosFisicosRequest> atributos) {
        this.atributos = atributos;
    }   
}