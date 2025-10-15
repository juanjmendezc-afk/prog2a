package co.edu.uniquindio.fx10.controlador;

import co.edu.uniquindio.fx10.modelo.Moto;
import co.edu.uniquindio.fx10.modelo.MotoRepository;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

/**
 * Controlador para el formulario de creación de motos
 */
public class FormularioMotoController {

    @FXML
    private TextField txtPlaca;

    @FXML
    private TextField txtMarca;

    @FXML
    private TextField txtModelo;

    @FXML
    private Button btnGuardar;

    @FXML
    private Button btnCancelar;

    private MotoRepository motoRepository;
    private DashboardController dashboardController;

    @FXML
    public void initialize() {
        motoRepository = MotoRepository.getInstancia();
    }

    public void setDashboardController(DashboardController dashboardController) {
        this.dashboardController = dashboardController;
    }

    @FXML
    private void onGuardarMoto() {
        if (!validarCampos()) {
            return;
        }

        try {
            String placa = txtPlaca.getText().trim();
            String marca = txtMarca.getText().trim();
            int modelo = Integer.parseInt(txtModelo.getText().trim());

            // Verificar si la placa ya existe
            if (motoRepository.buscarPorPlaca(placa) != null) {
                mostrarAlerta("Error", "Ya existe una moto con esa placa", Alert.AlertType.ERROR);
                return;
            }

            // Crear y guardar la moto
            Moto nuevaMoto = new Moto(placa, marca, modelo);
            motoRepository.agregarMoto(nuevaMoto);

            mostrarAlerta("Éxito", "Moto creada correctamente", Alert.AlertType.INFORMATION);
            limpiarCampos();

            // Volver al dashboard
            volverAlDashboard();

        } catch (NumberFormatException e) {
            mostrarAlerta("Error", "El modelo debe ser un año válido", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void onCancelar() {
        volverAlDashboard();
    }

    private void volverAlDashboard() {
        dashboardController.restaurarVista();
    }

    private boolean validarCampos() {
        if (txtPlaca.getText().trim().isEmpty()) {
            mostrarAlerta("Error de validación", "La placa es obligatoria", Alert.AlertType.WARNING);
            return false;
        }
        if (txtMarca.getText().trim().isEmpty()) {
            mostrarAlerta("Error de validación", "La marca es obligatoria", Alert.AlertType.WARNING);
            return false;
        }
        if (txtModelo.getText().trim().isEmpty()) {
            mostrarAlerta("Error de validación", "El modelo (año) es obligatorio", Alert.AlertType.WARNING);
            return false;
        }

        // Validar que el modelo sea un año razonable
        try {
            int modelo = Integer.parseInt(txtModelo.getText().trim());
            if (modelo < 1900 || modelo > 2030) {
                mostrarAlerta("Error de validación", "El modelo debe ser un año entre 1900 y 2030", Alert.AlertType.WARNING);
                return false;
            }
        } catch (NumberFormatException e) {
            mostrarAlerta("Error de validación", "El modelo debe ser un número válido", Alert.AlertType.WARNING);
            return false;
        }

        return true;
    }

    private void limpiarCampos() {
        txtPlaca.clear();
        txtMarca.clear();
        txtModelo.clear();
    }

    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}