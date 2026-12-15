package org.example.controller;

import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import org.example.DatosClinica;
import org.example.Mascota;
import org.example.Visita;

import java.time.LocalDate;

public class FichaController {

    @FXML
    private Label lblNombre;
    @FXML
    private Label lblEspecie;
    @FXML
    private Label lblNacimiento;
    @FXML
    private Label lblDueno;
    @FXML
    private Label lblTelefono;
    @FXML
    private Label lblUltimaVisita;
    @FXML
    private TableView<Visita> tablaVisitas;
    @FXML
    private TableColumn<Visita, String> colFecha;
    @FXML
    private TableColumn<Visita, String> colMotivo;
    @FXML
    private TableColumn<Visita, Double> colImporte;
    @FXML
    private Label lblTotal;
    @FXML
    private DatePicker dpFecha;
    @FXML
    private TextField txtMotivo;
    @FXML
    private TextField txtImporte;
    @FXML
    private Label lblError;

    private Mascota mascota;
    private Runnable alCambiar;

    @FXML
    public void initialize() {
        colFecha.setCellValueFactory(new PropertyValueFactory<>("fechaTexto"));
        colMotivo.setCellValueFactory(new PropertyValueFactory<>("motivo"));
        colImporte.setCellValueFactory(new PropertyValueFactory<>("importe"));
        colImporte.setCellFactory(columna -> new TableCell<Visita, Double>() {
            @Override
            protected void updateItem(Double item, boolean vacio) {
                super.updateItem(item, vacio);
                if (vacio || item == null) {
                    setText(null);
                } else {
                    setText(String.format("%.2f €", item));
                }
            }
        });
        dpFecha.setValue(LocalDate.now());
    }

    public void cargar(Mascota mascota, Runnable alCambiar) {
        this.mascota = mascota;
        this.alCambiar = alCambiar;
        lblNombre.setText(mascota.getNombre());
        lblEspecie.setText(mascota.getEspecie());
        lblNacimiento.setText(DatosClinica.formatear(mascota.getFechaNacimiento()));
        lblDueno.setText(mascota.getNombreDueno());
        lblTelefono.setText(mascota.getTelefonoDueno().isEmpty() ? "-" : mascota.getTelefonoDueno());
        tablaVisitas.setItems(mascota.getVisitas());
        refrescar();
    }

    private void refrescar() {
        lblUltimaVisita.setText(DatosClinica.formatear(mascota.getUltimaVisita()));
        lblTotal.setText(String.format("Total facturado: %.2f €", mascota.getTotalFacturado()));
    }

    @FXML
    private void registrarVisita() {
        LocalDate fecha = dpFecha.getValue();
        String motivo = txtMotivo.getText().trim();
        String textoImporte = txtImporte.getText().trim().replace(',', '.');

        if (fecha == null || motivo.isEmpty() || textoImporte.isEmpty()) {
            lblError.setText("Fecha, motivo e importe son obligatorios.");
            return;
        }

        double importe;
        try {
            importe = Double.parseDouble(textoImporte);
        } catch (NumberFormatException e) {
            lblError.setText("El importe debe ser un número.");
            return;
        }
        if (importe < 0) {
            lblError.setText("El importe no puede ser negativo.");
            return;
        }

        mascota.anadirVisita(new Visita(DatosClinica.nuevoIdVisita(), fecha, motivo, importe));
        txtMotivo.clear();
        txtImporte.clear();
        dpFecha.setValue(LocalDate.now());
        lblError.setText("");
        refrescar();
        alCambiar.run();
    }

    @FXML
    private void cerrar() {
        Stage stage = (Stage) txtMotivo.getScene().getWindow();
        stage.close();
    }
}