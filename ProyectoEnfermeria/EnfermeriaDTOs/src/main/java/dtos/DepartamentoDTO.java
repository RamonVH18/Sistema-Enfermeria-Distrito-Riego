package dtos;

/**
 *
 * @author Rodrigo Tovar Vidal
 * @author Leonardo Flores Leyva
 * @author Ramón Valencia Hernández
 * @author Isaac Eduardo Guerrero Ayón
 */
public class DepartamentoDTO {
    
    private String nombre;
    private Integer idJefeDepartamento;

    public DepartamentoDTO() {}

    public DepartamentoDTO(String nombre, Integer idJefeDepartamento) {
        this.nombre = nombre;
        this.idJefeDepartamento = idJefeDepartamento;
    }

    public String getNombre() {return nombre;}

    public Integer getIdJefeDepartamento() {return idJefeDepartamento;}

    public void setNombre(String nombre) {this.nombre = nombre;}

    public void setIdJefeDepartamento(Integer idJefeDepartamento) {this.idJefeDepartamento = idJefeDepartamento;}
}