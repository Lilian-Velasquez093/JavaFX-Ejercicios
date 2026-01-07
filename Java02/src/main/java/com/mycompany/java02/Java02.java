package com.mycompany.java02;

import javafx.application.Application;
import static javafx.application.Application.launch;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Java02 extends Application {

    @Override
    public void start(Stage primaryStage) {
        TextField numero1 = new TextField();
        numero1.setPromptText("Ingresa el primer número");

        TextField numero2 = new TextField();
        numero2.setPromptText("Ingresa el segundo número");

        ToggleGroup grupoOperaciones = new ToggleGroup();
        RadioButton suma = new RadioButton("Suma");
        suma.setToggleGroup(grupoOperaciones);
        suma.setSelected(true); 
        RadioButton resta = new RadioButton("Resta");
        resta.setToggleGroup(grupoOperaciones);

        RadioButton multiplicacion = new RadioButton("Multiplicación");
        multiplicacion.setToggleGroup(grupoOperaciones);

        RadioButton division = new RadioButton("División");
        division.setToggleGroup(grupoOperaciones);

        Button botonCalcular = new Button("Calcular");
        Label resultado = new Label("Resultado: ");

        botonCalcular.setOnAction(e -> {
            try {
                double num1 = Double.parseDouble(numero1.getText());
                double num2 = Double.parseDouble(numero2.getText());
                double res = 0;
                RadioButton seleccionado = (RadioButton) grupoOperaciones.getSelectedToggle();
                String operacion = seleccionado.getText();

                switch (operacion) {
                    case "Suma":
                        res = num1 + num2;
                        break;
                    case "Resta":
                        res = num1 - num2;
                        break;
                    case "Multiplicación":
                        res = num1 * num2;
                        break;
                    case "División":
                        if (num2 == 0) {
                            resultado.setText("Error: No se puede dividir por cero");
                            return;
                        }
                        res = num1 / num2;
                        break;
                }
                resultado.setText("Resultado: " + res);
            } catch (NumberFormatException ex) {
                resultado.setText("Error: Ingresa números válidos");
            }
        });

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));
        layout.getChildren().addAll(numero1, numero2, suma, resta, multiplicacion, division, botonCalcular, resultado);

        // Escena y escenario
        Scene scene = new Scene(layout, 350, 300);
        primaryStage.setTitle("Operaciones con Números");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}