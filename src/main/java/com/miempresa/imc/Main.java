package com.miempresa.imc;

import java.net.URL;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Clase de arranque de la aplicación JavaFX.
 */
public class Main extends Application {

    private static final String FXML_PATH = "/com/miempresa/imc/imc.fxml";
    private static final String CSS_PATH = "/com/miempresa/imc/estilos.css";

    @Override
    public void start(Stage primaryStage) throws Exception {
        URL fxmlUrl = getClass().getResource(FXML_PATH);
        if (fxmlUrl == null) {
            throw new IllegalStateException(
                    "No se encontró el archivo FXML en: " + FXML_PATH
                            + ". Verifica que esté en src/main/resources/com/miempresa/imc/."
            );
        }

        Parent root = FXMLLoader.load(fxmlUrl);
        Scene scene = new Scene(root);

        URL cssUrl = getClass().getResource(CSS_PATH);
        if (cssUrl == null) {
            throw new IllegalStateException(
                    "No se encontró el archivo CSS en: " + CSS_PATH
                            + ". Verifica que esté en src/main/resources/com/miempresa/imc/."
            );
        }
        scene.getStylesheets().add(cssUrl.toExternalForm());

        primaryStage.setTitle("Calculadora de IMC");
        primaryStage.setMinWidth(480);
        primaryStage.setMinHeight(640);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
