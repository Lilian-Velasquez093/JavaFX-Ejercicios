package com.mycompany.java01;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Java01 extends Application {

    @Override
    public void start(Stage primaryStage) {

        TextField numero1 = new TextField();
        numero1.setPromptText("Ingresa el primer número");

        TextField numero2 = new TextField();
        numero2.setPromptText("Ingresa el segundo número");

        Button botonSumar = new Button("Sumar");
        Label resultado = new Label("Resultado: ");

        botonSumar.setOnAction(e -> {
            try {
                double num1 = Double.parseDouble(numero1.getText());
                double num2 = Double.parseDouble(numero2.getText());
                double suma = num1 + num2;
                resultado.setText("Resultado: " + suma);
            } catch (NumberFormatException ex) {
                resultado.setText("Error: Ingresa números válidos");
            }
        });

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));
        layout.getChildren().addAll(numero1, numero2, botonSumar, resultado);

        // Escena y escenario
        Scene scene = new Scene(layout, 300, 200);
        primaryStage.setTitle("Suma de Números");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}