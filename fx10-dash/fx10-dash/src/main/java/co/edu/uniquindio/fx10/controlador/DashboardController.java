package co.edu.uniquindio.fx10.controlador;

import co.edu.uniquindio.fx10.App;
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
 * Controlador para el Dashboard principal
 */
public class DashboardController {

    @FXML
    private VBox contenedorPrincipal;

    @FXML
    private Label lblTitulo;

    @FXML
    private Button btnCrearProducto;

    @FXML
    private Button btnVerProductos;

    private List<Node> contenidoInicial;

    /**
     * Vista principal almacenada para poder volver sin recargar el FXML
     */
    private Parent vistaPrincipal;

    @FXML
    public void initialize() {
        // Guardar referencia inicial del contenido
        contenidoInicial = new ArrayList<>(contenedorPrincipal.getChildren());
    }

    @FXML
    private void onVerProductos() {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("/co/edu/uniquindio/fx10/vista/ListadoProducto.fxml"));
            Parent listado = loader.load();

            // Obtener el controlador del listado
            ListadoProductoController controller = loader.getController();
            controller.setDashboardController(this);

            // Reemplazar contenido en el contenedor principal
            contenedorPrincipal.getChildren().setAll(listado);

        } catch (IOException e) {
            mostrarAlerta("Error", "No se pudo cargar la vista de productos", Alert.AlertType.ERROR);
            e.printStackTrace();
        }
    }

    @FXML
    private void onVerFormulario() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/co/edu/uniquindio/fx10/vista/FormularioProducto.fxml"));
            Parent root = loader.load();

            // Pasar referencia al controlador
            FormularioProductoController formularioController = loader.getController();
            formularioController.setDashboardController(this);

            contenedorPrincipal.getChildren().setAll(root);

        } catch (IOException e) {
            mostrarAlerta("Error", "No se pudo cargar el formulario", Alert.AlertType.ERROR);
            e.printStackTrace();
        }
    }

    @FXML
    private void onCrearProducto() {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("/co/edu/uniquindio/fx10/vista/FormularioProducto.fxml"));
            Parent formulario = loader.load();

            // Pasar referencia al controlador del formulario
            FormularioProductoController controller = loader.getController();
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

    public void setVistaPrincipal(Parent vista) {
        this.vistaPrincipal = vista;
    }

    public Parent getVistaPrincipal() {
        return vistaPrincipal;
    }
}
