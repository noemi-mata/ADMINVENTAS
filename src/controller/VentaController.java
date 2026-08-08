package controller;

import dao.VentaDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Venta;

public class VentaController {

    @FXML
    private TextField txtMontos;

    @FXML
    private Label lblTotal;

    @FXML
    private Label lblMeta;

    @FXML
    private Label lblResultado;

    @FXML
    private TableView<Venta> tablaVentas;

    @FXML
    private TableColumn<Venta, Integer> colId;

    @FXML
    private TableColumn<Venta, Double> colMonto;

    @FXML
    private TableColumn<Venta, String> colFecha;

    private VentaDAO ventaDAO;

    private ObservableList<Venta> listaVentas;

    @FXML
    public void initialize() {

        ventaDAO = new VentaDAO();

        listaVentas =
                FXCollections.observableArrayList();

        colId.setCellValueFactory(
                new PropertyValueFactory<>("id")
        );

        colMonto.setCellValueFactory(
                new PropertyValueFactory<>("monto")
        );

        colFecha.setCellValueFactory(
                new PropertyValueFactory<>("fecha")
        );

        actualizarInformacion();
    }

    @FXML
    private void registrarVentas() {

        String textoMontos =
                txtMontos.getText().trim();

        if (textoMontos.isEmpty()) {

            mostrarMensaje(
                    "Advertencia",
                    "Ingresa al menos un monto."
            );

            return;
        }

        /*
         * Separamos los montos utilizando coma.
         *
         * Ejemplo:
         *
         * 500, 800, 1200, 300
         */

        String[] montos =
                textoMontos.split(",");

        int ventasRegistradas = 0;

        /*
         * CICLO FOR
         *
         * Recorremos todos los montos introducidos.
         */

        for (int i = 0; i < montos.length; i++) {

            try {

                double monto =
                        Double.parseDouble(
                                montos[i].trim()
                        );

                if (monto <= 0) {

                    mostrarMensaje(
                            "Error",
                            "El monto debe ser mayor a 0."
                    );

                    return;
                }

                Venta venta =
                        new Venta(monto);

                boolean registrado =
                        ventaDAO.registrarVenta(
                                venta
                        );

                if (registrado) {

                    ventasRegistradas++;
                }

            } catch (NumberFormatException e) {

                mostrarMensaje(
                        "Error",
                        "El monto '" +
                        montos[i].trim() +
                        "' no es válido."
                );

                return;
            }
        }

        if (ventasRegistradas > 0) {

            actualizarInformacion();

            mostrarMensaje(
                    "Ventas registradas",
                    "Se registraron " +
                    ventasRegistradas +
                    " venta(s) correctamente."
            );

            txtMontos.clear();
        }
    }

    @FXML
    private void actualizarInformacion() {

        double total =
                ventaDAO.obtenerTotalVentasDelDia();

        double meta =
                ventaDAO.obtenerMeta();

        lblTotal.setText(
                String.format(
                        "$%.2f",
                        total
                )
        );

        lblMeta.setText(
                String.format(
                        "$%.2f",
                        meta
                )
        );

        /*
         * SELECCIÓN IF / ELSE
         *
         * Comprobamos si se alcanzó la meta.
         */

        if (total >= meta && meta > 0) {

            lblResultado.setText(
                    "¡META SUPERADA!"
            );

            lblResultado.setStyle(
                    "-fx-text-fill: green;" +
                    "-fx-font-weight: bold;" +
                    "-fx-font-size: 18px;"
            );

        } else {

            double faltante =
                    meta - total;

            if (faltante < 0) {
                faltante = 0;
            }

            lblResultado.setText(
                    String.format(
                            "Falta $%.2f para alcanzar la meta",
                            faltante
                    )
            );

            lblResultado.setStyle(
                    "-fx-text-fill: #d97706;" +
                    "-fx-font-weight: bold;" +
                    "-fx-font-size: 16px;"
            );
        }

        cargarVentas();
    }

    private void cargarVentas() {

        listaVentas.clear();

        listaVentas.addAll(
                ventaDAO.obtenerVentasDelDia()
        );

        tablaVentas.setItems(
                listaVentas
        );
    }

    @FXML
    private void limpiarCampo() {

        txtMontos.clear();
    }

    private void mostrarMensaje(
            String titulo,
            String mensaje) {

        Alert alert =
                new Alert(
                        Alert.AlertType.INFORMATION
                );

        alert.setTitle(titulo);

        alert.setHeaderText(null);

        alert.setContentText(mensaje);

        alert.showAndWait();
    }
}