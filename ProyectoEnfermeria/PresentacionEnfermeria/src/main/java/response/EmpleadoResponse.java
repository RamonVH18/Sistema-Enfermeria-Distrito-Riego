package response;

/**
 *
 * @author Rodrigo Tovar Vidal
 * @author Leonardo Flores Leyva
 * @author Ramón Valencia Hernández
 * @author Isaac Eduardo Guerrero Ayón
 */
public class EmpleadoResponse {

    private Long idEmpleado;
    private String nombreCompleto;
    private String area;
    private Integer edad;
    private String tipoSangre;
    private String puesto;

    // Constructores, Getters y Setters
    public EmpleadoResponse() {}

    public Long getIdEmpleado() {return idEmpleado;}

    public void setIdEmpleado(Long idEmpleado) {this.idEmpleado = idEmpleado;}

    public String getNombreCompleto() {return nombreCompleto;}

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getArea() {return area;}

    public void setArea(String area) {this.area = area;}

    public Integer getEdad() {return edad;}

    public void setEdad(Integer edad) {this.edad = edad;}

    public String getTipoSangre() {return tipoSangre;}

    public void setTipoSangre(String tipoSangre) {this.tipoSangre = tipoSangre;}

    public String getPuesto() {return puesto;}

    public void setPuesto(String puesto) {this.puesto = puesto;}
}