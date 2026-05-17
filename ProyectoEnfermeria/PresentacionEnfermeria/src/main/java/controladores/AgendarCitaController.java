package controladores;

import clienteApi.ClienteApi;
import java.net.URL;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ResourceBundle;
import javafx.application.Platform;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import request.CrearCitaRequest;
import response.EmpleadoOptionResponse;
import utilerias.HorarioEnfermero;
import utilerias.User;

/**
 *
 * @author Ramon Valencia
 */
public class AgendarCitaController implements Initializable {
    
    @FXML
    private DatePicker dpFechaCita;
    @FXML
    private TextField tfBusqueda;
    @FXML
    private TableView<EmpleadoOptionResponse> tResultados;
    @FXML
    private TableColumn<EmpleadoOptionResponse, String> tColumna;
    
    @FXML
    private ComboBox<LocalTime> cbHora;
    @FXML
    private TextArea txtDescripcion;

    private final LocalTime HORA_INICIO = HorarioEnfermero.HORA_INICIO;
    private final LocalTime HORA_FIN = HorarioEnfermero.HORA_FIN;

    private final ClienteApi cliente = new ClienteApi();
    
    private PantallaCitasController controller;

    /**
     * Inicializador del controlador
     *
     * @param url
     * @param rb
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {

        LocalTime hora = HORA_INICIO;
        while (hora.isBefore(HORA_FIN)) {
            cbHora.getItems().add(hora);
            hora = hora.plusMinutes(15);
        }
        
        tColumna.setCellValueFactory(empleado -> new SimpleStringProperty(empleado.getValue().getNombre()));
        
        tfBusqueda.textProperty().addListener((obs, oldVal, newVal) -> {
            String filtro = (newVal == null || newVal.trim().isEmpty()) ? "" : newVal;
            actualizarListaEmpleados(filtro);
        });

        actualizarListaEmpleados("");
    }

    /**
     * Metodo para actualizar la lista de empleados y meter dentro del combobos
     * a los pacientes
     *
     * @param filtro
     */
    private void actualizarListaEmpleados(String filtro) {
        cliente.buscarEmpleadosPorFiltro(filtro).thenAccept(lista -> {
            Platform.runLater(() -> {
                ObservableList<EmpleadoOptionResponse> resultados = FXCollections.observableArrayList(lista);
                tResultados.setItems(resultados);
            });
        }).exceptionally(ex -> {
            cerrarVentana();
            mostrarAlerta("Error", "Error al cargar la lista de empleados. Contactar con servicio tecnico.", Alert.AlertType.ERROR);
            return null;
        });
    }

    /**
     * Metodo que se activa por un boton. Este metodo es el que se encarga de
     * agendar las citas
     */
    @FXML
    private void guardarCita() {
        if (validarCita()) {
            CrearCitaRequest cita = crearCita();
            cliente.enviarCita(cita).thenAccept(res -> {
                mostrarAlerta("Éxito", "La cita se ha agendado correctamente.", Alert.AlertType.INFORMATION);
                cerrarVentana();
                controller.cargarCitasPendientes();
            })
                    .exceptionally(ex -> {
                        mostrarAlerta("Error de Conexión", "No se pudo guardar la cita: " + ex.getCause().getMessage(), Alert.AlertType.ERROR);
                        return null;
                    });
        }
    }

    @FXML
    private void cancelar() { cerrarVentana(); }

    /**
     * Metodo para validar los campos de la cita y asegurarse de que no sean
     * nulos.
     *
     * @return
     */
    private boolean validarCita() {
        if (tResultados.getSelectionModel().getSelectedItem() == null) {
            mostrarAlerta("Error", "Debe seleccionar un empleado para agendar una cita.", Alert.AlertType.ERROR);
            return false;
        }
        if (dpFechaCita.getValue() == null || cbHora.getValue() == null) {
            mostrarAlerta("Error", "Debe agregar fecha y hora para agendar una cita.", Alert.AlertType.ERROR);
            return false;
        }
        if (txtDescripcion.getText().isEmpty()) {
            mostrarAlerta("Error", "Debe agregar un motivo para agendar una cita.", Alert.AlertType.ERROR);
            return false;
        }
        return true;
    }

    /**
     * Metodo auxiliar que crea una cita con la informacion de los campos.
     *
     * @return
     */
    private CrearCitaRequest crearCita() {
        EmpleadoOptionResponse seleccionado = tResultados.getSelectionModel().getSelectedItem();
        Integer idEmpleado = seleccionado.getIdEmpleado();
        LocalDateTime fechaCita = LocalDateTime.of(dpFechaCita.getValue(), cbHora.getValue());
        String motivo = txtDescripcion.getText();
        return new CrearCitaRequest(fechaCita, motivo, idEmpleado, User.getId());
    }

    /**
     * Metodo Auxiliar para cerrar una ventana
     */
    private void cerrarVentana() {
        Platform.runLater(() -> {
            if (tResultados.getScene() != null && tResultados.getScene().getWindow() != null) {
                Stage stage = (Stage) tResultados.getScene().getWindow();
                stage.close();
            }
        });
    }

    /**
     * Metodo Auxiliar para mostrar una ventana
     *
     * @param titulo
     * @param mensaje
     * @param tipo
     */
    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Platform.runLater(() -> {
            Alert alerta = new Alert(tipo);
            alerta.setTitle(titulo);
            alerta.setHeaderText(null);
            alerta.setContentText(mensaje);
            alerta.showAndWait();
        });
    }

    public void setObserver(PantallaCitasController controller) {
        this.controller = controller;
    }
}