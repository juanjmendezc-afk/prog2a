package co.edu.uniquindio.fx10.controlador;

import co.edu.uniquindio.fx10.modelo.Moto;
import co.edu.uniquindio.fx10.modelo.MotoRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class ListadoMotosController {
    @FXML
    private TableView<Moto> tablaMotos;

    @FXML
    private TableColumn<Moto, String> colPlaca;

    @FXML
    private TableColumn<Moto, String> colMarca;

    @FXML
    private TableColumn<Moto, Integer> colModelo;

    private ObservableList<Moto> listaMotos;
    private MotoRepository motoRepository;
    private DashboardController dashboardController;

    @FXML
    public void initialize() {
        motoRepository = MotoRepository.getInstancia();

        // Configurar las columnas de la tabla
        colPlaca.setCellValueFactory(new PropertyValueFactory<>("placa"));
        colMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
        colModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));

        // Cargar las motos
        cargarMotos();
    }

    @FXML
    public void cargarMotos() {
        listaMotos = FXCollections.observableArrayList(motoRepository.getMotos());
        tablaMotos.setItems(listaMotos);
    }

    @FXML
    private void onCancelar() {
        volverAlDashboard();
    }

    private void volverAlDashboard() {
        dashboardController.restaurarVista();
    }

    @FXML
    private void onEliminarMoto() {
        Moto motoSeleccionada = tablaMotos.getSelectionModel().getSelectedItem();

        if (motoSeleccionada == null) {
            mostrarAlerta("Advertencia", "Por favor seleccione una moto para eliminar", Alert.AlertType.WARNING);
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText("¿Está seguro de eliminar la moto?");
        confirmacion.setContentText("Moto: " + motoSeleccionada.getPlaca() + " - " + motoSeleccionada.getMarca());

        confirmacion.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                motoRepository.eliminarMoto(motoSeleccionada);
                cargarMotos();
                mostrarAlerta("Éxito", "Moto eliminada correctamente", Alert.AlertType.INFORMATION);
            }
        });
    }

    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    public void setDashboardController(DashboardController dashboardController) {
        this.dashboardController = dashboardController;
    }
}