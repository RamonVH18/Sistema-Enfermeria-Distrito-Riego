package mapper;

import entidades.Empleado;
import entidades.Usuario;
import response.UsuarioResponse;

/**
 *
 * @author Rodrigo Tovar Vidal
 * @author Leonardo Flores Leyva
 * @author Ramón Valencia Hernández
 * @author Isaac Eduardo Guerrero Ayón
 */
public class UsuarioMapper {

    public static UsuarioResponse toOptionResponse(Usuario u) {

        Empleado e = u.getEmpleado();

        return new UsuarioResponse(
                e.getId(),
                e.getNombres()
                + " " + e.getApellidoPaterno()
                + " " + e.getApellidoMaterno(),
                u.getEmail()
        );
    }

}