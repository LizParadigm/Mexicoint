/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package bylizzy.mexicoint.util.comun.controllers;

import bylizzy.mexicoint.core.modelos.Contenido;
import bylizzy.mexicoint.util.comun.interfaces.CompEncabezadoListener;
import bylizzy.mexicoint.util.interfaz.CerrarMenuLateralListener;
import bylizzy.mexicoint.util.services.Sesion.SesionService;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;

/**
 * FXML Controller class
 *
 * @author La rana
 */
public class CompEncabezadoController implements Initializable {

    @FXML
    private Button btn_cerrar_sesion;

    @FXML
    private Button btn_menu_lateral;

    //VARIABLES DE CONTROL
    private CompEncabezadoListener encabezadoListener;
    private Contenido contenido;
    

    @FXML
    void abrirMenu(ActionEvent event) {
        this.abrirMenuLateral();
    }

    @FXML
    void cerrarSesion(ActionEvent event) {
        this.borrarCredenciales();
    }

    @Override
    public void initialize(URL url ,ResourceBundle rb) {
    }

    public void setMenuLateral(CompEncabezadoListener controladorPadre) {
        this.encabezadoListener = controladorPadre;
    }

    private void abrirMenuLateral() {
        this.encabezadoListener.abrirMenu();
    }

    private void borrarCredenciales() {
        SesionService.cerrarSesion();
    }


}
