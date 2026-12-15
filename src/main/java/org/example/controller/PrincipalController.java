package org.example.controller;

import javafx.collections.ListChangeListener;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.example.DatosClinica;
import org.example.Mascota;
import org.example.Recursos;

import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;

public class PrincipalController {

    @FXML
    private TextField txtBuscar;
    @FXML
    private ComboBox<String> cmbEspecie;
    @FXML
    private TableView<Mascota> tablaMascotas;
    @FXML
    private TableColumn<Mascota, String> colNombre;
    @FXML
    private TableColumn<Mascota, String> colEspecie;
    @FXML
    private TableColumn<Mascota, String> colDueno;
    @FXML
    private Label lblResumen;
    @FXML
    private Label lblTotales;

    private FilteredList<Mascota> filtrada;

    @FXML
    public void initialize() {
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colEspecie.setCellValueFactory(new PropertyValueFactory<>("especie"));
        colDueno.setCellValueFactory(new PropertyValueFactory<>("nombreDueno"));

        filtrada = new FilteredList<>(DatosClinica.getMascotas(), m -> true);
        tablaMascotas.setItems(filtrada);

        cmbEspecie.getItems().add("Todas");
        cmbEspecie.getItems().addAll(DatosClinica.ESPECIES);
        cmbEspecie.setValue("Todas");

        txtBuscar.textProperty().addListener((obs, anterior, nuevo) -> filtrar());
        cmbEspecie.valueProperty().addListener((obs, anterior, nuevo) -> filtrar());

        DatosClinica.getMascotas().addListener((ListChangeListener<Mascota>) cambio -> actualizarResumen());

        tablaMascotas.setOnMouseClicked(evento -> {
            if (evento.getClickCount() == 2) {
                abrirFicha();
            }
        });

        actualizarResumen();
    }

    private void filtrar() {
        String texto = txtBuscar.getText().toLowerCase().trim();
        String especie = cmbEspecie.getValue();
        filtrada.setPredicate(m -> {
            boolean coincideNombre = m.getNombre().toLowerCase().contains(texto);
            boolean coincideEspecie = especie == null || especie.equals("Todas") || m.getEspecie().equals(especie);
            return coincideNombre && coincideEspecie;
        });
    }

    public void actualizarResumen() {
        Map<String, Integer> conteo = new TreeMap<>();
        for (Mascota m : DatosClinica.getMascotas()) {
            conteo.merge(m.getEspecie(), 1, Integer::sum);
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Integer> e : conteo.entrySet()) {
            if (sb.length() > 0) {
                sb.append("  |  ");
            }
            sb.append(e.getKey()).append(": ").append(e.getValue());
        }
        if (sb.length() == 0) {
            sb.append("Sin mascotas");
        }
        lblResumen.setText("Mascotas por especie -> " + sb);
        lblTotales.setText(String.format("Visitas: %d  |  Total facturado: %.2f €",
                DatosClinica.getTotalVisitas(), DatosClinica.getTotalFacturado()));
    }

    @FXML
    private void abrirAlta() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/alta.fxml"));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle("Alta de mascota");
            stage.getIcons().add(Recursos.icono());
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void abrirFicha() {
        Mascota seleccionada = tablaMascotas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            avisar("Selecciona una mascota del listado.");
            return;
        }
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ficha.fxml"));
            Parent root = loader.load();
            FichaController controlador = loader.getController();
            controlador.cargar(seleccionada, this::actualizarResumen);
            Stage stage = new Stage();
            stage.setTitle("Ficha de mascota");
            stage.getIcons().add(Recursos.icono());
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void darDeBaja() {
        Mascota seleccionada = tablaMascotas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            avisar("Selecciona una mascota del listado.");
            return;
        }
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION,
                "¿Seguro que quieres eliminar a " + seleccionada.getNombre() + "?",
                ButtonType.YES, ButtonType.NO);
        alerta.setTitle("Confirmar baja");
        alerta.setHeaderText(null);
        if (alerta.showAndWait().orElse(ButtonType.NO) == ButtonType.YES) {
            DatosClinica.getMascotas().remove(seleccionada);
        }
    }

    private void avisar(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION, mensaje);
        alerta.setHeaderText(null);
        alerta.showAndWait();
    }
}