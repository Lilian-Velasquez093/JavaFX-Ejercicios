package com.mycompany.java03;

import javafx.application.Application;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Java03 extends Application {

    private final ObservableList<Persona> listaPersonas =
            FXCollections.observableArrayList();

    @Override
    public void start(Stage primaryStage) {

        TextField campoNombre = new TextField();
        campoNombre.setPromptText("Nombre");

        TextField campoApellido = new TextField();
        campoApellido.setPromptText("Apellido");

        TextField campoEdad = new TextField();
        campoEdad.setPromptText("Edad");

        Button botonAgregar = new Button("Agregar");
        Label mensaje = new Label();

        TableView<Persona> tabla = new TableView<>();
        tabla.setItems(listaPersonas);

        TableColumn<Persona, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));

        TableColumn<Persona, String> colApellido = new TableColumn<>("Apellido");
        colApellido.setCellValueFactory(new PropertyValueFactory<>("apellido"));

        TableColumn<Persona, Integer> colEdad = new TableColumn<>("Edad");
        colEdad.setCellValueFactory(new PropertyValueFactory<>("edad"));

        tabla.getColumns().addAll(colNombre, colApellido, colEdad);
        tabla.setPrefHeight(200);

        botonAgregar.setOnAction(e -> {
            try {
                String nombre = campoNombre.getText().trim();
                String apellido = campoApellido.getText().trim();
                int edad = Integer.parseInt(campoEdad.getText().trim());

                if (nombre.isEmpty() || apellido.isEmpty()) {
                    mensaje.setText("Nombre y apellido obligatorios");
                    return;
                }

                listaPersonas.add(new Persona(nombre, apellido, edad));

                campoNombre.clear();
                campoApellido.clear();
                campoEdad.clear();
                mensaje.setText("Persona agregada correctamente");

            } catch (NumberFormatException ex) {
                mensaje.setText("Edad inválida");
            }
        });

        HBox formulario = new HBox(10,
                campoNombre, campoApellido, campoEdad, botonAgregar);
        formulario.setPadding(new Insets(10));

        VBox layout = new VBox(10, formulario, mensaje, tabla);
        layout.setPadding(new Insets(20));

        Scene scene = new Scene(layout, 600, 400);
        primaryStage.setTitle("Formulario y Tabla de Personas");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

    static class Persona {

        private final SimpleStringProperty nombre;
        private final SimpleStringProperty apellido;
        private final SimpleIntegerProperty edad;

        public Persona(String nombre, String apellido, int edad) {
            this.nombre = new SimpleStringProperty(nombre);
            this.apellido = new SimpleStringProperty(apellido);
            this.edad = new SimpleIntegerProperty(edad);
        }

        public String getNombre() {
            return nombre.get();
        }

        public String getApellido() {
            return apellido.get();
        }

        public int getEdad() {
            return edad.get();
        }
    }
}



