package co.edu.uniquindio.fx10.controlador;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Controlador para el Dashboard principal de Motos
 */
public class DashboardController {

    @FXML
    private VBox contenedorPrincipal;

    @FXML
    private Label lblTitulo;

    @FXML
    private Button btnCrearMoto;

    @FXML
    private Button btnVerMotos;

    private List<Node> contenidoInicial;

    @FXML
    public void initialize() {
        // Guardar referencia inicial del contenido
        contenidoInicial = new ArrayList<>(contenedorPrincipal.getChildren());
        lblTitulo.setText("Sistema de Gestión de Motos");
    }

    @FXML
    private void onVerMotos() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/co/edu/uniquindio/fx10/vista/ListadoMotos.fxml"));
            Parent listado = loader.load();

            // Obtener el controlador del listado
            ListadoMotosController controller = loader.getController();
            controller.setDashboardController(this);

            // Reemplazar contenido en el contenedor principal
            contenedorPrincipal.getChildren().setAll(listado);

        } catch (IOException e) {
            mostrarAlerta("Error", "No se pudo cargar la vista de motos", Alert.AlertType.ERROR);
            e.printStackTrace();
        }
    }

    @FXML
    private void onCrearMoto() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/co/edu/uniquindio/fx10/vista/FormularioMoto.fxml"));
            Parent formulario = loader.load();

            // Pasar referencia al controlador del formulario
            FormularioMotoController controller = loader.getController();
            controller.setDashboardController(this);

            contenedorPrincipal.getChildren().clear();
            contenedorPrincipal.getChildren().add(formulario);

        } catch (IOException e) {
            mostrarAlerta("Error", "No se pudo cargar el formulario", Alert.AlertType.ERROR);
            e.printStackTrace();
        }
    }

    /**
     * Restaura la vista del dashboard sin volver a cargar el FXML
     */
    public void restaurarVista() {
        contenedorPrincipal.getChildren().setAll(contenidoInicial);
    }

    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}