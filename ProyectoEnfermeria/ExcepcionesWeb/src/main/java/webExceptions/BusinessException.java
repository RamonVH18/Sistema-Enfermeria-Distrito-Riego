package webExceptions;

import lombok.Getter;
import org.springframework.http.HttpStatus;

/**
 *
 * @author Rodrigo Tovar Vidal
 * @author Leonardo Flores Leyva
 * @author Ramón Valencia Hernández
 * @author Isaac Eduardo Guerrero Ayón
 */
@Getter
public abstract class BusinessException extends RuntimeException {
    
    private final HttpStatus status;
    private final String codigo;

    protected BusinessException(String mensaje, HttpStatus status, String codigo) {
        super(mensaje);
        this.status = status;
        this.codigo = codigo;
    }

    public HttpStatus getStatus() {return status;}

    public String getCodigo() {return codigo;}
    
}