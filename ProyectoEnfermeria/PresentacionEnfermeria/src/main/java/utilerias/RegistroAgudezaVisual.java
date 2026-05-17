/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utilerias;

import javafx.beans.property.SimpleStringProperty;

/**
 *
 * @author Ramon Valencia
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