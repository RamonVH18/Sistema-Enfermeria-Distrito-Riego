/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utilerias;

import java.util.HashMap;
import java.util.Map;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.layout.VBox;

/**
 *
 * @author Ramon Valencia
 */
public class TablaAgudezaVisual extends VBox {

    private final Label lblTitulo;
    private final TableView<RegistroAgudezaVisual> tableView;
    private final TextArea txtNota;
    private final ObservableList<RegistroAgudezaVisual> listaDatos;
    
    private Map<String, Object> mapa = new HashMap<>();

    public TablaAgudezaVisual() {
        // 1. Título principal como en la imagen
        lblTitulo = new Label("AGUDEZA VISUAL");
        lblTitulo.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");

        tableView = new TableView<>();
        tableView.setEditable(true);
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        // --- COLUMNAS ---
        
        // Columna Base: Identificador del Ojo
        TableColumn<RegistroAgudezaVisual, String> colOjo = new TableColumn<>("OJO");
        colOjo.setCellValueFactory(data -> data.getValue().ojoProperty());
        colOjo.setPrefWidth(120);
        colOjo.setEditable(false); // El nombre del ojo no cambia

        // Columna Lentes (Cabecera principal + subcolumna de datos)
        TableColumn<RegistroAgudezaVisual, String> colLentesPadre = new TableColumn<>("LENTES");
        TableColumn<RegistroAgudezaVisual, String> colLentesData = new TableColumn<>(""); 
        colLentesData.setCellValueFactory(data -> data.getValue().lentesProperty());
        colLentesData.setCellFactory(TextFieldTableCell.forTableColumn());
        colLentesPadre.getColumns().add(colLentesData);

        // Columna Campo Visual
        TableColumn<RegistroAgudezaVisual, String> colCampoPadre = new TableColumn<>("CAMPO VISUAL");
        TableColumn<RegistroAgudezaVisual, String> colCampoData = new TableColumn<>("");
        colCampoData.setCellValueFactory(data -> data.getValue().campoVisualProperty());
        colCampoData.setCellFactory(TextFieldTableCell.forTableColumn());
        colCampoPadre.getColumns().add(colCampoData);

        // Columna Visión Cromática
        TableColumn<RegistroAgudezaVisual, String> colCromaticaPadre = new TableColumn<>("VISIÓN CROMÁTICA");
        TableColumn<RegistroAgudezaVisual, String> colCromaticaData = new TableColumn<>("");
        colCromaticaData.setCellValueFactory(data -> data.getValue().visionCromaticaProperty());
        colCromaticaData.setCellFactory(TextFieldTableCell.forTableColumn());
        colCromaticaPadre.getColumns().add(colCromaticaData);

        // Añadir todas las columnas principales a la tabla
        tableView.getColumns().addAll(colOjo, colLentesPadre, colCampoPadre, colCromaticaPadre);

        // --- DATOS ---
        listaDatos = FXCollections.observableArrayList(
            new RegistroAgudezaVisual("OJO IZQUIERDO"),
            new RegistroAgudezaVisual("OJO DERECHO")
        );
        tableView.setItems(listaDatos);

        // --- CONFIGURACIÓN DE ESTILO Y BLOQUEO ---
        // Ajuste de altura exacto para las dos filas + cabecera doble
        tableView.setPrefHeight(115); 

        tableView.getColumns().forEach(col -> {
            col.setReorderable(false);
            col.setResizable(false);
            col.setSortable(false);
            // Aplicar a las subcolumnas también internamente
            col.getColumns().forEach(subCol -> {
                subCol.setReorderable(false);
                subCol.setResizable(false);
                subCol.setSortable(false);
            });
        });

        // --- SECCIÓN DE NOTA (Como fila final independiente) ---
        // Como la nota de la imagen abarca todo el ancho inferior, un TextArea 
        // abajo de la tabla emula mejor el formato impreso que meterlo en una celda.
        Label lblNota = new Label("NOTA:");
        lblNota.setStyle("-fx-font-weight: bold;");
        txtNota = new TextArea();
        txtNota.setPromptText("Escriba observaciones adicionales aquí...");
        txtNota.setPrefHeight(60);
        txtNota.setWrapText(true);

        VBox boxNota = new VBox(2, lblNota, txtNota);

        // Layout final del componente personalizado
        this.setSpacing(8);
        this.getChildren().addAll(lblTitulo, tableView, boxNota);
    }

    public void crearMapa() {
        mapa.clear();
        for (RegistroAgudezaVisual r : listaDatos) {
            
            Map<String, String> ojo = new HashMap<>();
            
            ojo.put("lentes", r.lentesProperty().getValue());
            ojo.put("vision_cromatica", r.visionCromaticaProperty().getValue());
            ojo.put("campo_visual", r.campoVisualProperty().getValue());
            String o = "OJO DERECHO".equals(r.ojoProperty().getValue()) ? "ojo_derecho" : "ojo_izquierdo";
            mapa.put(o, ojo);
            mapa.put("nota", txtNota.getText());
        }
        mapa.put("tipo", lblTitulo.getText());

    }
    
    public Map<String, Object> getMapa() {
        return mapa;
    }
}
