package controladores;

import clienteApi.ClienteApi;
import java.io.IOException;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;
import request.IniciarSesionRequest;
import utilerias.User;

/**
 * FXML Controller class
 *
 * @author Rodrigo Tovar Vidal
 * @author Leonardo Flores Leyva
 * @author Ramón Valencia Hernández
 * @author Isaac Eduardo Guerrero Ayón
 */
public class IniciarSesionController {

    @FXML
    private TextField txtEmail;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private Button btnIniciarSesion;

    private final ClienteApi cliente = new ClienteApi();

    @FXML
    private void handleLogin() {
        String email = txtEmail.getText();
        String password = txtPassword.getText();

        if (email.isEmpty() || password.isEmpty()) {
            mostrarAlerta("Error", "Por favor, rellena todos los campos.", AlertType.ERROR);
            return;
        }

        IniciarSesionRequest request = new IniciarSesionRequest(email, password);

        // Llamamos al método y nos suscribimos al resultado
        cliente.inicioSesionRequest(request).thenAccept(usuario -> {
            // Platform.runLater es OBLIGATORIO para tocar la UI desde un hilo async
            Platform.runLater(() -> {
                // Extrae el id obtenido
                Integer id = usuario.getIdUsuario();
                // Verifica el id y lo almacena en la clase estática si no hay problemas
                if(id != null && id > 0){
                    // El id del enfermero es almacenado en una clase estática
                    User.setId(usuario.getIdUsuario());
                    User.setNombre(usuario.getNombre());
                    // Se informa al usuario que ha iniciado sesión correctamente
                    mostrarAlerta("Éxito", "Bienvenido " + usuario.getNombre(), AlertType.INFORMATION);
                    // Se accede al sistema
                    sesionIniciada();
                } else {
                    mostrarAlerta("Error", "Ha ocurrido un error al iniciar sesión. Por favor, contacte al departamento de sistemas.", AlertType.ERROR);
                }
            });
        }).exceptionally(ex -> {
            Platform.runLater(() -> {
                mostrarAlerta("Error", "No se pudo iniciar sesión. Correo o contraseña incorrectos.", AlertType.INFORMATION);
            });
            return null;
        });
    }
    
    @FXML
    private void enterLogin(KeyEvent event){
        if(event.getCode() == KeyCode.ENTER){
            handleLogin();
        }
    }

    private void mostrarAlerta(String titulo, String mensaje, AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private void sesionIniciada(){
        try {
            // 1. Cargar el FXML de la nueva pantalla
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/vistas/MenuPrincipal.fxml"));
            Parent root = loader.load();

            // 2. Crear la escena (puedes pasarle el tamaño o dejar que use el del FXML)
            Scene scene = new Scene(root);
            // Cargar tu CSS a la nueva ventana
            scene.getStylesheets().add(getClass().getResource("/styles/menuprincipal.css").toExternalForm());

            // 3. Crear el nuevo "Escenario" (Ventana)
            Stage stage = new Stage();
            stage.setTitle("Menu Principal - Distrito de Riego");

            stage.setScene(scene);
            stage.getIcons().add(new Image(getClass().getResource("/images/logo.png").toExternalForm()));
            stage.show();

            // 4. CERRAR la ventana de Login
            Stage stageLogin = (Stage) btnIniciarSesion.getScene().getWindow();
            stageLogin.close();

        } catch (IOException e) {
            System.err.println("Error al abrir la ventana de Nueva Cita: " + e.getMessage());
        }
    }
}