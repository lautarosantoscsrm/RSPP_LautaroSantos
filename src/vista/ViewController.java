
package vista;

import excepciones.ValidacionException;
import java.io.IOException;
import java.util.ArrayList;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import modelo.*;
import persistencia.*;
import servicio.GestorAtracciones;

public class ViewController {

    @FXML private TextField txtId;
    @FXML private TextField txtNombre;
    @FXML private TextField txtCapacidad;
    @FXML private TextField txtCosto;
    @FXML private TextField txtAnio;
    @FXML private TextField txtExtra;
    @FXML private ComboBox<String> cmbTipo;
    @FXML private ComboBox<Fabricante> cmbFabricante;
    @FXML private ListView<Atraccion> lstAtracciones;
    @FXML private Label lblExtra;
    @FXML private Label lblMensaje;

    private GestorAtracciones gestor;
    private ArchivoTexto archivos = new ArchivoTexto();
    private boolean listo;

    @FXML
    private void initialize() {
        cmbTipo.getItems().setAll("Mecanica", "Acuatica");

        gestor = new GestorAtracciones(
                new ArchivoBinario<ArrayList<Atraccion>>("atracciones.bin"));

        try {
            cmbFabricante.getItems().setAll(
                    archivos.cargarFabricantes());
            gestor.cargar();
            listo = true;
            listar();
            nuevo();
            lblMensaje.setText("Sistema listo");
        } catch (IOException | ClassNotFoundException e) {
            lblMensaje.setText("Error al iniciar: " + e.getMessage());
        }
    }

    private boolean disponible() {
        if (!listo) {
            lblMensaje.setText(
                    "Revise fabricantes.json y el archivo de atracciones");
        }
        return listo;
    }

    @FXML
    private void cambiarTipo() {
        boolean mecanica = "Mecanica".equals(cmbTipo.getValue());
        lblExtra.setText(mecanica
                ? "Velocidad maxima (km/h)"
                : "Profundidad maxima (m)");
    }

    @FXML
    private void nuevo() {
        lstAtracciones.getSelectionModel().clearSelection();
        txtId.setEditable(true);
        txtId.clear();
        txtNombre.clear();
        txtCapacidad.clear();
        txtCosto.clear();
        txtAnio.clear();
        txtExtra.clear();
        cmbFabricante.setValue(null);
        cmbTipo.setValue("Mecanica");
        cambiarTipo();
    }

    @FXML
    private void seleccionar() {
        Atraccion a = lstAtracciones.getSelectionModel().getSelectedItem();
        if (a == null) {
            return;
        }

        txtId.setText(String.valueOf(a.getIdAtraccion()));
        txtId.setEditable(false);
        txtNombre.setText(a.getNombre());
        txtCapacidad.setText(String.valueOf(a.getCapacidadMaxima()));
        txtCosto.setText(String.valueOf(a.getCostoMantenimientoMensual()));
        txtAnio.setText(String.valueOf(a.getAnioInstalacion()));

        cmbFabricante.setValue(null);
        for (Fabricante f : cmbFabricante.getItems()) {
            if (f.getId() == a.getFabricante().getId()) {
                cmbFabricante.setValue(f);
                break;
            }
        }

        if (a instanceof AtraccionMecanica) {
            cmbTipo.setValue("Mecanica");
            txtExtra.setText(String.valueOf(
                    ((AtraccionMecanica) a).getVelocidadMaxima()));
        } else {
            cmbTipo.setValue("Acuatica");
            txtExtra.setText(String.valueOf(
                    ((AtraccionAcuatica) a).getProfundidadMaxima()));
        }
        cambiarTipo();
    }

    private Atraccion formulario(int id) throws ValidacionException {
        try {
            String nombre = txtNombre.getText().trim();
            int capacidad = Integer.parseInt(txtCapacidad.getText().trim());
            double costo = Double.parseDouble(
                    txtCosto.getText().trim().replace(',', '.'));
            int anio = Integer.parseInt(txtAnio.getText().trim());
            double extra = Double.parseDouble(
                    txtExtra.getText().trim().replace(',', '.'));
            Fabricante fabricante = cmbFabricante.getValue();

            if ("Mecanica".equals(cmbTipo.getValue())) {
                return new AtraccionMecanica(
                        id, nombre, capacidad, costo, anio, fabricante, extra);
            }

            if ("Acuatica".equals(cmbTipo.getValue())) {
                return new AtraccionAcuatica(
                        id, nombre, capacidad, costo, anio, fabricante, extra);
            }

            throw new ValidacionException("Seleccione el tipo");
        } catch (NumberFormatException e) {
            throw new ValidacionException("Revise los campos numericos");
        }
    }

    @FXML
    private void agregar() {
        if (!disponible()) return;

        try {
            int id = Integer.parseInt(txtId.getText().trim());
            gestor.agregar(formulario(id));
            listar();
            nuevo();
            lblMensaje.setText("Atraccion agregada y guardada");
        } catch (NumberFormatException e) {
            lblMensaje.setText("El ID debe ser un numero entero");
        } catch (ValidacionException | IOException e) {
            lblMensaje.setText(e.getMessage());
        }
    }

    @FXML
    private void modificar() {
        if (!disponible()) return;

        try {
            Atraccion a = lstAtracciones.getSelectionModel().getSelectedItem();
            if (a == null) {
                throw new ValidacionException("Seleccione una atraccion");
            }

            gestor.modificar(formulario(a.getIdAtraccion()));
            listar();
            nuevo();
            lblMensaje.setText("Atraccion modificada y guardada");
        } catch (ValidacionException | IOException e) {
            lblMensaje.setText(e.getMessage());
        }
    }

    @FXML
    private void eliminar() {
        if (!disponible()) return;

        try {
            Atraccion a = lstAtracciones.getSelectionModel().getSelectedItem();
            if (a == null) {
                throw new ValidacionException("Seleccione una atraccion");
            }

            Alert aviso = new Alert(Alert.AlertType.CONFIRMATION);
            aviso.setHeaderText("Eliminar esta atraccion?");
            aviso.setContentText(a.toString());

            if (aviso.showAndWait().orElse(ButtonType.CANCEL)
                    != ButtonType.OK) {
                return;
            }

            gestor.eliminar(a);
            listar();
            nuevo();
            lblMensaje.setText("Atraccion eliminada y cambios guardados");
        } catch (ValidacionException | IOException e) {
            lblMensaje.setText(e.getMessage());
        }
    }

    @FXML
    private void listar() {
        if (!disponible()) return;
        lstAtracciones.getItems().setAll(gestor.listar());
    }

    @FXML
    private void guardar() {
        if (!disponible()) return;

        try {
            gestor.guardar();
            lblMensaje.setText("Atracciones guardadas");
        } catch (IOException e) {
            lblMensaje.setText(e.getMessage());
        }
    }

    @FXML
    private void exportar() {
        if (!disponible()) return;

        try {
            archivos.exportar(gestor.listar());
            lblMensaje.setText("Exportado en alta_capacidad.txt");
        } catch (IOException e) {
            lblMensaje.setText(e.getMessage());
        }
    }

    @FXML
    private void verAltaCapacidad() {
        if (!disponible()) return;

        try {
            mostrarVentana("Atracciones de alta capacidad",
                    archivos.leerExportacion());
        } catch (IOException e) {
            lblMensaje.setText("Primero exporte el archivo. "
                    + e.getMessage());
        }
    }

    @FXML
    private void verCostoTotal() {
        if (!disponible()) return;

        mostrarVentana("Costo total de mantenimiento",
                "Mantenimiento mensual total: $" + gestor.costoTotal());
    }

    private void mostrarVentana(String titulo, String contenido) {
        TextArea texto = new TextArea(contenido);
        texto.setEditable(false);
        texto.setWrapText(true);

        Stage ventana = new Stage();
        ventana.setTitle(titulo);
        ventana.setScene(new Scene(texto, 700, 350));
        ventana.show();
    }
}