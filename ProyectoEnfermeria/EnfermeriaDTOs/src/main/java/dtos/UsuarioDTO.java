package dtos;

/**
 *
 * @author Rodrigo Tovar Vidal
 * @author Leonardo Flores Leyva
 * @author Ramón Valencia Hernández
 * @author Isaac Eduardo Guerrero Ayón
 */
public class UsuarioDTO {
    
    private final String email;
    private final String password;

    public UsuarioDTO(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public String getEmail() {return email;}

    public String getPassword() {return password;}
}