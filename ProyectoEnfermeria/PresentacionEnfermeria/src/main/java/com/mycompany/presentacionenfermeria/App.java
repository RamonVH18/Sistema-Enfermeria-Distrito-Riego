package com.mycompany.presentacionenfermeria;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import javafx.scene.image.Image;

/**
 * @author Rodrigo Tovar Vidal
 * @author Leonardo Flores Leyva
 * @author Ramón Valencia Hernández
 * @author Isaac Eduardo Guerrero Ayón
 */
public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/vistas/IniciarSesion.fxml"));
        scene = new Scene(root);
        scene.getStylesheets().add(getClass().getResource("/styles/iniciarsesion.css").toExternalForm());
        stage.setScene(scene);
        stage.getIcons().add(new Image(getClass().getResource("/images/logo.png").toExternalForm()));
        stage.show();
    }

    public static void setRoot(String fxml) throws IOException {scene.setRoot(loadFXML(fxml));}

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {launch();}
}