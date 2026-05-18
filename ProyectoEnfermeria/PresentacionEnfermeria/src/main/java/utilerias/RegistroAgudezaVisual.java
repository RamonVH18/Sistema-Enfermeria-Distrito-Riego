package utilerias;

import javafx.beans.property.SimpleStringProperty;

/**
 *
 * @author Rodrigo Tovar Vidal
 * @author Leonardo Flores Leyva
 * @author Ramón Valencia Hernández
 * @author Isaac Eduardo Guerrero Ayón
 */
public class RegistroAgudezaVisual {
    private final SimpleStringProperty ojo = new SimpleStringProperty(); // "OJO DER." u "OJO IZQ."
    private final SimpleStringProperty lentes = new SimpleStringProperty("");
    private final SimpleStringProperty campoVisual = new SimpleStringProperty("");
    private final SimpleStringProperty visionCromatica = new SimpleStringProperty("");

    public RegistroAgudezaVisual(String ojo) {
        this.ojo.set(ojo);
    }

    // Getters para las Properties (necesarios para el CellValueFactory)
    public SimpleStringProperty ojoProperty() { return ojo; }
    public SimpleStringProperty lentesProperty() { return lentes; }
    public SimpleStringProperty campoVisualProperty() { return campoVisual; }
    public SimpleStringProperty visionCromaticaProperty() { return visionCromatica; }
}