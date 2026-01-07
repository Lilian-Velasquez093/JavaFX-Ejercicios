package com.mycompany.java05;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Java05 extends Application {

    private ObservableList<Persona> listaPersonas = FXCollections.observableArrayList();

    @Override
    public void start(Stage stage) {

        TextField txtNombre = new TextField();
        txtNombre.setPromptText("Nombre");

        TextField txtApellido = new TextField();
        txtApellido.setPromptText("Apellido");

        TextField txtEdad = new TextField();
        txtEdad.setPromptText("Edad");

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

        Button btnAgregar = new Button("Agregar");
        Button btnModificar = new Button("Modificar");
        Button btnEliminar = new Button("Eliminar");

        btnAgregar.setOnAction(e -> {

            Dialog<Persona> dialog = new Dialog<>();
            dialog.setTitle("Agregar Persona");
            dialog.setHeaderText("Ingrese los datos");

            ButtonType btnAceptar = new ButtonType("Agregar", ButtonBar.ButtonData.OK_DONE);
            dialog.getDialogPane().getButtonTypes().addAll(btnAceptar, ButtonType.CANCEL);

            TextField nombreDialog = new TextField();
            nombreDialog.setPromptText("Nombre");

            TextField apellidoDialog = new TextField();
            apellidoDialog.setPromptText("Apellido");

            TextField edadDialog = new TextField();
            edadDialog.setPromptText("Edad");

            VBox contenido = new VBox(10, nombreDialog, apellidoDialog, edadDialog);
            dialog.getDialogPane().setContent(contenido);

            dialog.setResultConverter(boton -> {
                if (boton == btnAceptar) {
                    try {
                        return new Persona(
                                nombreDialog.getText(),
                                apellidoDialog.getText(),
                                Integer.parseInt(edadDialog.getText())
                        );
                    } catch (Exception ex) {
                        mensaje.setText("Datos inválidos");
                    }
                }
                return null;
            });

            dialog.showAndWait().ifPresent(persona -> {
                listaPersonas.add(persona);
                mensaje.setText("Persona agregada");
            });
        });

        btnModificar.setOnAction(e -> {
            Persona seleccionada = tabla.getSelectionModel().getSelectedItem();
            if (seleccionada == null) {
                mensaje.setText("Seleccione una persona");
                return;
            }

            try {
                seleccionada.setNombre(txtNombre.getText());
                seleccionada.setApellido(txtApellido.getText());
                seleccionada.setEdad(Integer.parseInt(txtEdad.getText()));
                tabla.refresh();
                mensaje.setText("Persona modificada");
            } catch (Exception ex) {
                mensaje.setText("Error al modificar");
            }
        });

        btnEliminar.setOnAction(e -> {
            Persona seleccionada = tabla.getSelectionModel().getSelectedItem();
            if (seleccionada == null) {
                mensaje.setText("Seleccione una persona");
                return;
            }

            listaPersonas.remove(seleccionada);
            limpiar(txtNombre, txtApellido, txtEdad);
            mensaje.setText("Persona eliminada");
        });

        tabla.getSelectionModel().selectedItemProperty().addListener((obs, old, p) -> {
            if (p != null) {
                txtNombre.setText(p.getNombre());
                txtApellido.setText(p.getApellido());
                txtEdad.setText(String.valueOf(p.getEdad()));
            }
        });

        HBox form = new HBox(10, txtNombre, txtApellido, txtEdad);
        HBox botones = new HBox(10, btnAgregar, btnModificar, btnEliminar);

        VBox root = new VBox(10, form, botones, mensaje, tabla);
        root.setPadding(new Insets(20));

        stage.setScene(new Scene(root, 600, 400));
        stage.setTitle("CRUD Personas");
        stage.show();
    }

    private void limpiar(TextField... campos) {
        for (TextField c : campos) c.clear();
    }

    public static void main(String[] args) {
        launch(args);
    }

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

