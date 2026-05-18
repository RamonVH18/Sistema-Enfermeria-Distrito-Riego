package request;

/**
 *
 * @author Rodrigo Tovar Vidal
 * @author Leonardo Flores Leyva
 * @author Ramón Valencia Hernández
 * @author Isaac Eduardo Guerrero Ayón
 */
public class IniciarSesionRequest {

    private String email;
    private String password;

    public IniciarSesionRequest() {}

    public IniciarSesionRequest(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public String getEmail() {return email;}

    public String getPassword() {return password;}

    public void setEmail(String email) {this.email = email;}

    public void setPassword(String password) {this.password = password;}
}