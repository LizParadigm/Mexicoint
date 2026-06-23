/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package bylizzy.mexicoint.modulos.cliente.controllers;

import bylizzy.mexicoint.core.modelos.Contenido;
import bylizzy.mexicoint.modulos.cliente.services.HomeService;
import bylizzy.mexicoint.util.services.escena.RutasService;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.layout.VBox;

/**
 * FXML Controller class
 *
 * @author La rana
 */
public class HomeController implements Initializable {

    @FXML
    private VBox contenedor_home;
    
    // VARIABLES DE CONTROL
    HomeService control = new HomeService();
    Contenido contenido= new Contenido();
    RutasService rut = new RutasService();
    
    @Override
    public void initialize(URL url ,ResourceBundle rb) {
        this.cargarProductoPrincipal();
    }  

    private void cargarProductoPrincipal() {
        try{
        FXMLLoader productoCargado= this.contenido.cargarHijo(this.contenedor_home,rut.COMPONENTE_PRODUCTO_INFO);
        ProductoPrincipalController producto= productoCargado.getController();
        } catch(IOException e){
            e.printStackTrace();
        }
    }
}
