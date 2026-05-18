package interfaces;

import response.UsuarioResponse;

/**
 *
 * @author Rodrigo Tovar Vidal
 * @author Leonardo Flores Leyva
 * @author Ramón Valencia Hernández
 * @author Isaac Eduardo Guerrero Ayón
 */
public interface IServicioUsuarios {
    /**
     * 
     * @param email
     * @param password
     * @return 
     */
    public UsuarioResponse login(String email, String password);
}