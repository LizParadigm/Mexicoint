/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package bylizzy.mexicoint.modulos.cliente.controllers;

import bylizzy.mexicoint.core.modelos.Contenido;
import bylizzy.mexicoint.modulos.cliente.interfaces.ProductoListener;
import bylizzy.mexicoint.modulos.cliente.modelos.Producto;
import bylizzy.mexicoint.modulos.cliente.services.CompMenuLateralService;
import bylizzy.mexicoint.util.interfaz.CerrarMenuLateralListener;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;

/**
 * FXML Controller class
 *
 * @author La rana
 */
public class CompMenuLateralController implements Initializable {

    @FXML
    private VBox contenedor_productos_credito;

    @FXML
    private VBox contenedor_productos_debito;

    @FXML
    private VBox contenedor_productos_obtenidos;

    @FXML
    private VBox contenedor_productos_solicitables;

    @FXML
    private VBox menu_lateral;

    @FXML
    private Rectangle overlay;

    //VARIABLES DE CONTROL
    CompMenuLateralService control = new CompMenuLateralService();
    Contenido contenido = new Contenido();

    private CerrarMenuLateralListener cerrar;
    private ProductoListener producto;
    
    @FXML
    void cerrarMenuLateral(MouseEvent event) {
        this.cerrarMenu();
    }

    @Override
    public void initialize(URL url ,ResourceBundle rb) {
        contenido.overlay(overlay);
        this.cargarProductos();
        this.cargarProductossolicitables();
    }

    public void setCerrarMenuLateral(CerrarMenuLateralListener controlador) {
        this.cerrar = controlador;
    }

    private void cerrarMenu() {
        this.cerrar.cerrarMenuLateral();
    }

    private void cargarProductos() {
        for (Producto p: control.getProductos().getLista()){
            this.definirBotonObtenidos(p);
        }
    }
    
    private void cambiarProductoPrincipal(int id) {
        producto.cambiarPrincipal(id);
    }
    
    private void definirBotonObtenidos(Producto p) {
        Button btn = new Button();
        btn.setUserData(p.getId());
        btn.setText(p.getNombre());
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.getStyleClass().add("menu-producto");
        btn.setOnAction(event -> {
            int id = (int)btn.getUserData();
            cambiarProductoPrincipal(id);
            System.out.println("Producto: " + id);
        });
        this.contenedor_productos_obtenidos.getChildren().add(btn);
    }
    

    private void cargarProductossolicitables() {
        //productos debito
        //falta controlar que se pueda ocultar si no hay productos solicitables
        if (!this.control.getProductosSolicitables().getDisponibles().getCredito().isEmpty()) {
            this.control.cambiarVisibilidad(this.contenedor_productos_credito,true);
            for (Producto p : control.getProductosSolicitables().getDisponibles().getCredito()) {
                this.definirBotonObtenibles(p ,this.contenedor_productos_credito);
            }
        } else {
            this.control.cambiarVisibilidad(this.contenedor_productos_credito,false);
        }

        //productos creditos
        //falta controlar que se pueda ocultar si no hay productos solicitables
        if (!this.control.getProductosSolicitables().getDisponibles().getDebito().isEmpty()) {
            this.control.cambiarVisibilidad(this.contenedor_productos_debito,true);
            for (Producto p : control.getProductosSolicitables().getDisponibles().getDebito()) {
                this.definirBotonObtenibles(p ,this.contenedor_productos_debito);
            }
        } else {
            this.control.cambiarVisibilidad(this.contenedor_productos_debito,false);
        }
    }
    

    private void definirBotonObtenibles(Producto p ,VBox contenedor) {
        Button btn = new Button();
        btn.setUserData(p.getId());
        btn.setText(p.getNombre());
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.getStyleClass().add("menu-producto");
        btn.setOnAction(event -> {
            int id = (int)btn.getUserData();
            solicitarProducto(id ,btn.getText());
            System.out.println("Producto: " + id);
        });
        contenedor.getChildren().add(btn);
    }
    public void setProductoSolicitado(ProductoListener controlador){
        this.producto=controlador;
    }
    
    private void solicitarProducto(int id,String nombre){
        producto.solicitar(id,nombre);
    }
    
}
