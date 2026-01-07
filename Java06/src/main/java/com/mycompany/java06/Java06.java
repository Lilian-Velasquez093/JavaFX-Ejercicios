package com.mycompany.java06;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.Optional;

public class Java06 extends Application {

    private final ObservableList<Persona> listaPersonas =
            FXCollections.observableArrayList();

    @Override
    public void start(Stage stage) {

        // ===== TABLA =====
        TableView<Persona> tabla = new TableView<>();
        tabla.setItems(listaPersonas);

        TableColumn<Persona, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));

        TableColumn<Persona, String> colApellido = new TableColumn<>("Apellido");
        colApellido.setCellValueFactory(new PropertyValueFactory<>("apellido"));

        TableColumn<Persona, Integer> colEdad = new TableColumn<>("Edad");
        colEdad.setCellValueFactory(new PropertyValueFactory<>("edad"));

        tabla.getColumns().addAll(colNombre, colApellido, colEdad);
        tabla.setPrefHeight(250);

        // ===== BOTONES =====
        Button btnAgregar = new Button("Agregar");
        Button btnModificar = new Button("Modificar");
        Button btnEliminar = new Button("Eliminar");

        Label mensaje = new Label();

        // ===== AGREGAR =====
        btnAgregar.setOnAction(e -> {
            Optional<Persona> resultado = mostrarDialogoPersona(null);
            resultado.ifPresent(p -> {
                listaPersonas.add(p);
                mensaje.setText("Persona agregada");
            });
        });

        // ===== MODIFICAR =====
        btnModificar.setOnAction(e -> {
            Persona seleccionada = tabla.getSelectionModel().getSelectedItem();

            if (seleccionada == null) {
                mensaje.setText("Seleccione una persona");
                return;
            }

            Optional<Persona> resultado =
                    mostrarDialogoPersona(seleccionada);

            resultado.ifPresent(p -> {
                seleccionada.setNombre(p.getNombre());
                seleccionada.setApellido(p.getApellido());
                seleccionada.setEdad(p.getEdad());
                tabla.refresh();
                mensaje.setText("Persona modificada");
            });
        });

        // ===== ELIMINAR =====
        btnEliminar.setOnAction(e -> {
            Persona seleccionada = tabla.getSelectionModel().getSelectedItem();
            if (seleccionada == null) {
                mensaje.setText("Seleccione una persona");
                return;
            }
            listaPersonas.remove(seleccionada);
            mensaje.setText("Persona eliminada");
        });

        HBox botones = new HBox(10, btnAgregar, btnModificar, btnEliminar);
        VBox root = new VBox(10, botones, mensaje, tabla);
        root.setPadding(new Insets(20));

        stage.setScene(new Scene(root, 600, 400));
        stage.setTitle("CRUD Personas");
        stage.show();
    }

    // ===== DIÁLOGO =====
    private Optional<Persona> mostrarDialogoPersona(Persona persona) {

        Dialog<Persona> dialog = new Dialog<>();
        dialog.setTitle("Persona");
        dialog.setHeaderText(
                persona == null ? "Agregar Persona" : "Modificar Persona"
        );

        ButtonType aceptar =
                new ButtonType("Aceptar", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes()
                .addAll(aceptar, ButtonType.CANCEL);

        TextField txtNombre = new TextField();
        TextField txtApellido = new TextField();
        TextField txtEdad = new TextField();

        if (persona != null) {
            txtNombre.setText(persona.getNombre());
            txtApellido.setText(persona.getApellido());
            txtEdad.setText(String.valueOf(persona.getEdad()));
        }

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));

        grid.add(new Label("Nombre:"), 0, 0);
        grid.add(txtNombre, 1, 0);
        grid.add(new Label("Apellido:"), 0, 1);
        grid.add(txtApellido, 1, 1);
        grid.add(new Label("Edad:"), 0, 2);
        grid.add(txtEdad, 1, 2);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(boton -> {
            if (boton == aceptar) {
                try {
                    return new Persona(
                            txtNombre.getText(),
                            txtApellido.getText(),
                            Integer.parseInt(txtEdad.getText())
                    );
                } catch (Exception e) {
                    return null;
                }
            }
            return null;
        });

        return dialog.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }

    // ===== CLASE INTERNA =====
    public static class Persona {
        private String nombre;
        private String apellido;
        private int edad;

        public Persona(String nombre, String apellido, int edad) {
            this.nombre = nombre;
            this.apellido = apellido;
            this.edad = edad;
        }

        public String getNombre() { return nombre; }
        public void setNombre(String nombre) { this.nombre = nombre; }

        public String getApellido() { return apellido; }
        public void setApellido(String apellido) { this.apellido = apellido; }

        public int getEdad() { return edad; }
        public void setEdad(int edad) { this.edad = edad; }
    }
}
