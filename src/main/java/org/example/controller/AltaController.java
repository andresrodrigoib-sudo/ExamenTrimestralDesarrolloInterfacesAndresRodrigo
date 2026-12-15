package org.example.controller;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.stage.Stage;
import org.example.DatosClinica;
import org.example.Mascota;

public class AltaController {

    @FXML
    private TextField txtNombre;
    @FXML
    private ComboBox<String> cmbEspecie;
    @FXML
    private DatePicker dpNacimiento;
    @FXML
    private TextField txtDueno;
    @FXML
    private TextField txtTelefono;
    @FXML
    private Label lblError;

    @FXML
    public void initialize() {
        cmbEspecie.getItems().addAll(DatosClinica.ESPECIES);
        txtTelefono.setTextFormatter(new TextFormatter<String>(cambio ->
                cambio.getControlNewText().matches("\\d*") ? cambio : null));
    }

    @FXML
    private void guardar() {
        String nombre = txtNombre.getText().trim();
        String especie = cmbEspecie.getValue();
        String dueno = txtDueno.getText().trim();
        String telefono = txtTelefono.getText().trim();

        if (nombre.isEmpty() || especie == null || dueno.isEmpty()) {
            lblError.setText("Nombre, especie y dueño son obligatorios.");
            return;
        }
        if (!telefono.matches("\\d*")) {
            lblError.setText("El telefono solo admite numeros.");
            return;
        }

        Mascota mascota = new Mascota(DatosClinica.nuevoIdMascota(), nombre, especie,
                dpNacimiento.getValue(), dueno, telefono);
        DatosClinica.getMascotas().add(mascota);
        cerrar();
    }

    @FXML
    private void cancelar() {
        cerrar();
    }

    private void cerrar() {
        Stage stage = (Stage) txtNombre.getScene().getWindow();
        stage.close();
    }
}