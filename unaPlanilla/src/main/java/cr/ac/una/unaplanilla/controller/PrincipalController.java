/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package cr.ac.una.unaplanilla.controller;

import cr.ac.una.unaplanilla.model.EmpleadoDto;
import cr.ac.una.unaplanilla.util.AppContext;
import cr.ac.una.unaplanilla.util.FlowController;
import io.github.palexdev.materialfx.controls.MFXButton;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author Oscar
 */
public class PrincipalController extends Controller implements Initializable {

    @FXML
    private BorderPane root;
    @FXML
    private MFXButton btnHome;
    @FXML
    private ImageView imgHome;
    @FXML
    private Label txtUser;
    
    private EmpleadoDto empleado;
    @FXML
    private Label txtEmpleadoNombre;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        btnHome.setText("");
        imgHome.fitHeightProperty().bind(btnHome.heightProperty());
        imgHome.fitWidthProperty().bind(btnHome.widthProperty());
        empleado = (EmpleadoDto) AppContext.getInstance().get("UsuarioActual");
        txtUser.setText(empleado.getUsuario());
        txtEmpleadoNombre.setText(empleado.getNombre() + " " + empleado.getPrimerApellido());
    }    

    @Override
    public void initialize() {
        
    }

    @FXML
    private void onActionBtnEmpleados(ActionEvent event) {
        FlowController.getInstance().goView("EmpleadoView");
    }

    @FXML
    private void onActionBtnTiposPlanilla(ActionEvent event) {
        FlowController.getInstance().goView("TiposPlanillaView");


    }

    @FXML
    private void onActionBtnSalir(ActionEvent event) {
        FlowController.getInstance().salir();
    }

    @FXML
    private void onActionBtnHome(ActionEvent event) {
        FlowController.getInstance().goMain();
    }

    @FXML
    private void onActionBtnCerrarSesion(ActionEvent event) {
        this.empleado = new EmpleadoDto();
        AppContext.getInstance().delete("UsuarioActual");
        FlowController.getInstance().goViewInWindow("LoginView");
        ((Stage)btnHome.getScene().getWindow()).close();
    }
    
}
