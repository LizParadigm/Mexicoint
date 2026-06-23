/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package bylizzy.mexicoint.modulos.autentificacion.controllers;

import bylizzy.mexicoint.core.modelos.Contenido;
import bylizzy.mexicoint.modulos.autentificacion.interfaces.ContenedorListener;
import bylizzy.mexicoint.modulos.autentificacion.services.ModuloAutentificacionService;
import bylizzy.mexicoint.util.services.escena.RutasService;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;

/**
 * FXML Controller class
 *
 * @author La rana
 */
public class PaginaAutentificacionController implements Initializable {

    @FXML
    private HBox fondo;

    @FXML
    private Pane fondo_1;

    @FXML
    private Pane fondo_2;

    @FXML
    private StackPane contenedor_controladores;

    @FXML
    private StackPane contenedor_logo;

    // VARIABLES DE CONTROL
    ModuloAutentificacionService control = new ModuloAutentificacionService();
    Contenido controlContenido = new Contenido();
    RutasService rut = new RutasService();

    @Override
    public void initialize(URL url ,ResourceBundle rb) {
        this.control.cambiarVisibilidad(this.contenedor_controladores ,true);

        try {

            contenedorHijo(this.contenedor_controladores ,"");
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    private void contenedorHijo(StackPane contenedorPadre ,String fxml) throws IOException {
        try {
            //contendio default
            if (fxml == null || fxml.isEmpty()) {
                fxml = this.rut.COMPONENTE_INICIAR_SESION;
            }

            //contenido
            FXMLLoader vistaCargada = this.controlContenido.cargarHijo(contenedorPadre ,fxml);

            //se añade la interfaz del listener
            ContenedorListener controlador = vistaCargada.getController();

            if (fxml.equals(this.rut.COMPONENTE_RECUPERAR_CUENTA)) {
                this.control.cambiarClaseCSS(this.fondo_2);
                this.control.cambiarVisibilidad(this.contenedor_logo ,false);
            } else if (fxml.equals("ok")) {
                this.controlContenido.cambiarVista(fxml);
            } else {
                this.control.cambiarClaseCSS(this.fondo_1);
                this.control.cambiarVisibilidad(this.contenedor_logo ,true);
            }

            //listener:
            this.listenerContenido(controlador);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void listenerContenido(ContenedorListener ref) {
        ref.cambiarControlador().addListener((observable ,viejo ,fxmlNuevo) -> {
            try {
                //se intenta actualizar 
                this.actualizarContenedorHijo(fxmlNuevo);
            } catch (IOException e) {
                e.printStackTrace();
            }
        });
    }

    private void actualizarContenedorHijo(String fxmlNuevo) throws IOException {
        this.controlContenido.borrarHijo(this.contenedor_controladores);

        this.contenedorHijo(this.contenedor_controladores ,fxmlNuevo);
    }

}
