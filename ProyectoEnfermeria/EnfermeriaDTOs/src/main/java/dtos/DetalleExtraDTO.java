package dtos;

/**
 *
 * @author Rodrigo Tovar Vidal
 * @author Leonardo Flores Leyva
 * @author Ramón Valencia Hernández
 * @author Isaac Eduardo Guerrero Ayón
 */
public class DetalleExtraDTO {
    
    private Integer id;    
    private String detalle;

    public DetalleExtraDTO() {}

    public DetalleExtraDTO(Integer id, String detalle) {
        this.id = id;
        this.detalle = detalle;
    }

    public DetalleExtraDTO(String detalle) {
        this.detalle = detalle;
    }

    public Integer getId() {return id;}

    public String getDetalle() {return detalle;}

    public void setId(Integer id) {this.id = id;}

    public void setDetalle(String detalle) {this.detalle = detalle;}    
}