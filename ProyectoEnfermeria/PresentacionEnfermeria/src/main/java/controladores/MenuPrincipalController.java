package controladores;

import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import utilerias.User;

/**
 * FXML Controller class
 *
 * @author Rodrigo Tovar Vidal
 * @author Leonardo Flores Leyva
 * @author Ramón Valencia Hernández
 * @author Isaac Eduardo Guerrero Ayón
 */
public class MenuPrincipalController implements Initializable {

    @FXML
    private StackPane mainLayout;
    
    @FXML
    private Label lblNombreEnfermero;
    
    private final Map<String, Node> pantallas = new HashMap<>();

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        try {
            lblNombreEnfermero.setText(User.getNombre());
            cargarPantalla("PantallaCitas", "/vistas/pantallaCitas.fxml");
            cargarPantalla("HistorialPacientes", "/vistas/HistorialPacientes.fxml");
            cargarPantalla("InformesSalud", "/vistas/InformesSalud.fxml");
            mostrarPantalla("PantallaCitas", "/styles/pantallaCitas.css");
        } catch (IOException e) {
            System.err.println("Error al cargar el menú principal: " + e.getMessage());
        }
    }

    private void cargarPantalla(String nombre, String ruta) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(ruta));
        Node pantalla = loader.load();
        pantalla.setVisible(false);
        pantalla.setManaged(false);
        pantallas.put(nombre, pantalla);
        mainLayout.getChildren().add(pantalla);
    }

    private void mostrarPantalla(String nombre, String estilo) {
        Node nodo = pantallas.get(nombre);
        if (nodo == null) {return;}

        // Limpiar estilos anteriores...
        nodo.getStyleClass().removeIf(s -> s.endsWith("-theme"));

        // Lógica de visibilidad Y management
        pantallas.values().forEach(n -> {
            n.setVisible(false);
            n.setManaged(false); // Deja de afectar el layout si está oculto
        });

        nodo.setVisible(true);
        nodo.setManaged(true); // Vuelve a calcular su layout al mostrarse
        nodo.toFront();
    }

    @FXML
    private void mostrarCitas() {
        mostrarPantalla("PantallaCitas", "/styles/pantallaCitas.css");
    }

    @FXML
    private void mostrarHistorial() {
        mostrarPantalla("HistorialPacientes", "/styles/HistorialPacientes.css");
    }

    @FXML
    private void mostrarInformes() {
        mostrarPantalla("InformesSalud", "/styles/InformesSalud.css");
    }

    @FXML
    private void logout() {
        // Crea menú de confirmación
        Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmAlert.setTitle("Confirmación");
        confirmAlert.setHeaderText("¿Está seguro de que desea cerrar la sesión?");
        
        // Muestra el menú al usuario
        ButtonType resultado = confirmAlert.showAndWait().orElse(null);
        
        // Si hace click en el botón de 'OK'
        if (resultado != null && resultado == ButtonType.OK) {
            try {
                Parent root = FXMLLoader.load(getClass().getResource("/vistas/IniciarSesion.fxml"));
                Scene scene = new Scene(root);
                scene.getStylesheets().add(getClass().getResource("/styles/iniciarsesion.css").toExternalForm());

                Stage stageMenu = (Stage) mainLayout.getScene().getWindow();

                Stage stage = new Stage();
                stage.setScene(scene);

                // Mostrar ventana de inicio de sesión
                stage.show();

                // Cerrar ventana actual
                stageMenu.close();

            } catch (IOException ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setContentText("Ha ocurrido un error inesperado al intentar cerrar la sesión.");
                alert.showAndWait();
            }
        }
    }
}