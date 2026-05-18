package exception;

import org.springframework.http.HttpStatus;
import webExceptions.BusinessException;

/**
 *
 * @author Rodrigo Tovar Vidal
 * @author Leonardo Flores Leyva
 * @author Ramón Valencia Hernández
 * @author Isaac Eduardo Guerrero Ayón
 */
public class UsuarioException extends BusinessException  {
    /**
     * Creates a new instance of <code>CitasException</code> without detail
     * message.
     * @param mensaje
     * @param status
     * @param codigo
     */
    public UsuarioException(String mensaje, HttpStatus status, String codigo) {
        super(mensaje, status, codigo);
    }
}