/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package bylizzy.mexicoint.modulos.cliente.controllers;

import bylizzy.mexicoint.core.modelos.Contenido;
import bylizzy.mexicoint.modulos.cliente.interfaces.ProductoDetalladoListener;
import bylizzy.mexicoint.modulos.cliente.interfaces.ProductoListener;
import bylizzy.mexicoint.modulos.cliente.services.ModuloClienteService;
import bylizzy.mexicoint.util.comun.controllers.CompEncabezadoController;
import bylizzy.mexicoint.util.comun.interfaces.CompEncabezadoListener;
import bylizzy.mexicoint.util.interfaz.CerrarMenuLateralListener;
import bylizzy.mexicoint.util.services.escena.RutasService;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.layout.StackPane;

/**
 * FXML Controller class
 *
 * @author La rana
 */
public class ModuloClienteController implements Initializable ,CompEncabezadoListener ,CerrarMenuLateralListener ,ProductoListener,ProductoDetalladoListener {

    @FXML
    private StackPane contenedor_contenido;

    @FXML
    private StackPane contenedor_encabezado;

    @FXML
    private StackPane contenedor_encabezado_menu;

    @FXML
    private StackPane contenedor_popup;

    // VARIABLES DE CONTROL
    ModuloClienteService control = new ModuloClienteService();
    Contenido contenido = new Contenido();
    RutasService rut = new RutasService();

    @Override
    public void initialize(URL url ,ResourceBundle rb) {
        // cargar encabezado
        this.cargarEncabezado();
        this.cargarContenido();
        // cargar contenido

        control.cambiarVisibilidad(this.contenedor_encabezado_menu ,false);
        control.cambiarVisibilidad(this.contenedor_popup ,false);
    }

    private void cargarEncabezado() {
        try {
            FXMLLoader encabezadoCargado = this.contenido.cargarHijo(this.contenedor_encabezado ,rut.COMPONENTE_ENCABEZADO);
            CompEncabezadoController encabezado = encabezadoCargado.getController();
            encabezado.setMenuLateral(this);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void abrirMenu() {
        this.control.cambiarVisibilidad(this.contenedor_encabezado_menu ,true);
        this.cargarMenuLateral();
    }

    private void cargarMenuLateral() {
        try {
            FXMLLoader menuLateralCargado = this.contenido.cargarHijo(this.contenedor_encabezado_menu ,rut.COMPONENTE_MENU_LATERAL_CLIENTE);
            CompMenuLateralController menuLateral = menuLateralCargado.getController();
            menuLateral.setCerrarMenuLateral(this);
            menuLateral.setProductoSolicitado(this);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void cerrarMenuLateral() {
        this.cerrarMenuLateral(this.contenedor_encabezado_menu);
    }

    private void cerrarMenuLateral(StackPane contenedor) {
        this.contenido.borrarHijo(contenedor);
        this.control.cambiarVisibilidad(contenedor ,false);
    }

    @Override
    public void cambiarPrincipal(int id) {
        System.out.println(id);
    }

    @Override
    public void solicitar(int id ,String nombre) {
        System.out.println(id + " " + nombre);
    }

    private void cargarContenido() {
        try {
            FXMLLoader contenidoCargado = this.contenido.cargarHijo(this.contenedor_contenido ,rut.COMPONENTE_COMP_HOME_CLIENTE);
            HomeController home = contenidoCargado.getController();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void cambiarProducto(int id ,String nombre) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
