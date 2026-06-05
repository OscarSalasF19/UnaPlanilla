/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package cr.ac.una.unaplanilla.controller;

import cr.ac.una.unaplanilla.model.TiposPlanillaDto;
import cr.ac.una.unaplanilla.service.TipoPlanillaService;
import cr.ac.una.unaplanilla.util.AppContext;
import cr.ac.una.unaplanilla.util.Respuesta;
import io.github.palexdev.materialfx.controls.MFXButton;
import io.github.palexdev.materialfx.controls.MFXTextField;
import io.github.palexdev.materialfx.enums.FloatMode;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.VBox;

/**
 * FXML Controller class
 *
 * @author Oscar
 */
public class PantallaBusquedaController extends Controller implements Initializable {

    @FXML
    private VBox vBoxParametros;
    @FXML
    private MFXButton btnFiltrar;
    @FXML
    private TableView<TiposPlanillaDto> tbvParametros;
    @FXML
    private MFXButton btnAceptar;

    private String vistaOrigen;

    private MFXTextField parametro1;
    private MFXTextField parametro2;
    private MFXTextField parametro3;

    private ArrayList<TableColumn<TiposPlanillaDto, String>> tbcTipoPlanilla;
    private ArrayList<TableColumn<TiposPlanillaDto, String>> tbcEmpleados;

    private TiposPlanillaDto planilla = new TiposPlanillaDto();

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        vistaOrigen = new String();
        vistaOrigen = (String) AppContext.getInstance().get("vistaOrigen");
        if (vistaOrigen.equals("TipoPlanilla")) {

            vBoxParametros.setPadding(new Insets(10, 5, 5, 10));
            vBoxParametros.setSpacing(10);

            parametro1 = new MFXTextField();
            parametro2 = new MFXTextField();
            parametro3 = new MFXTextField();

            parametro1.setFloatMode(FloatMode.BORDER);
            parametro1.setFloatingText("codigo");
            parametro1.setMaxWidth(Double.MAX_VALUE);

            parametro2.setFloatMode(FloatMode.BORDER);
            parametro2.setFloatingText("descripcion");
            parametro2.setMaxWidth(Double.MAX_VALUE);

            parametro3.setFloatMode(FloatMode.BORDER);
            parametro3.setFloatingText("id empleado");
            parametro3.setMaxWidth(Double.MAX_VALUE);

            vBoxParametros.getChildren().addAll(parametro1, parametro2, parametro3);

            TableColumn<TiposPlanillaDto, String> columnaCodigo = new TableColumn<>("codigo");
            columnaCodigo.setPrefWidth(100);
            columnaCodigo.setCellValueFactory(cd -> cd.getValue().getCodigoProperty());
            TableColumn<TiposPlanillaDto, String> columnaDescripcion = new TableColumn<>("descripcion");
            columnaDescripcion.setPrefWidth(300);
            columnaDescripcion.setCellValueFactory(cd -> cd.getValue().getDescripcionProperty());
            TableColumn<TiposPlanillaDto, String> columnaPlanillasPorMes = new TableColumn<>("planillas por mes");
            columnaPlanillasPorMes.setPrefWidth(100);
            columnaPlanillasPorMes.setCellValueFactory(cd -> cd.getValue().getPlanillasXMesProperty());

            tbvParametros.getColumns().addAll(columnaCodigo, columnaDescripcion, columnaPlanillasPorMes);
            tbcTipoPlanilla = new ArrayList<>();
            tbcTipoPlanilla.add(columnaCodigo);
            tbcTipoPlanilla.add(columnaDescripcion);
            tbcTipoPlanilla.add(columnaPlanillasPorMes);

        } else if (vistaOrigen.equals("Empleados")) {

        }
    }

    @FXML
    private void onActionBtnFiltrar(ActionEvent event) {
        try {
            tbvParametros.getItems().clear();
            Respuesta respuesta = new TipoPlanillaService().getPlanillasFiltro(parametro1.getText(), parametro2.getText(), parametro3.getText());
            if (respuesta.getEstado()) {
                ArrayList<TiposPlanillaDto> planillas = (ArrayList<TiposPlanillaDto>) respuesta.getResultado("TipoPlanilla");
                for (TiposPlanillaDto planilla : planillas) {
                    tbvParametros.getItems().add(planilla);
                }
                tbvParametros.refresh();
            }

        } catch (Exception e) {
        }
    }

    @FXML
    private void onActionBtnAceptar(ActionEvent event) {
        TiposPlanillaDto planillaSeleccionada = tbvParametros.getSelectionModel().getSelectedItem();
        if (planillaSeleccionada != null) {
            AppContext.getInstance().set("idPlanilla", planillaSeleccionada.getId());
            getStage().close();
        }

    }

    @Override
    public void initialize() {
    }

}
