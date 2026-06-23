/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package bylizzy.mexicoint.modulos.autentificacion.controllers;

import bylizzy.mexicoint.modulos.autentificacion.interfaces.ContenedorListener;
import bylizzy.mexicoint.modulos.autentificacion.services.CompRecuperarCuentaService;
import bylizzy.mexicoint.util.services.escena.RutasService;
import bylizzy.mexicoint.util.services.validaciones.ValidacionesService;
import bylizzy.mexicoint.util.services.validaciones.ValidacionesService.Validacion;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Text;

/**
 * FXML Controller class
 *
 * @author La rana
 */
public class CompRecuperarCuentaController implements Initializable ,ContenedorListener {

    @FXML
    private Button btn_paso_1;

    @FXML
    private Button btn_paso_2;

    @FXML
    private Button btn_paso_3;

    @FXML
    private TextField campo_codigo;

    @FXML
    private PasswordField campo_confirmar_contrasena;

    @FXML
    private PasswordField campo_contrasena;

    @FXML
    private TextField campo_curp;

    @FXML
    private GridPane datos_paso_1;

    @FXML
    private GridPane datos_paso_2;

    @FXML
    private GridPane datos_paso_3;

    @FXML
    private Label error_codigo;

    @FXML
    private Label error_confirmar_contrasena;

    @FXML
    private Label error_contrasena;

    @FXML
    private Label error_curp;

    @FXML
    private Text texto_instruccion;

    @FXML
    private ImageView icon_cerrar;

    /* VARIABLESD DE CONTROL */
    CompRecuperarCuentaService control = new CompRecuperarCuentaService();
    ValidacionesService validar = new ValidacionesService();
    RutasService rut = new RutasService();

    private final StringProperty cambiarControlador = new SimpleStringProperty();

    @Override
    public StringProperty cambiarControlador() {
        return cambiarControlador;
    }

    @Override
    public void initialize(URL url ,ResourceBundle rb) {
        controlarVisibilidad();

        campo_curp.setTextFormatter(control.crearFormato(validar::regexCurp ,true));
        campo_codigo.setTextFormatter(control.crearFormato(validar::regexCodigo ,false));
        campo_contrasena.setTextFormatter(control.crearFormato(validar::regexContrasena ,false));
    }

    @FXML
    public void cerrar(MouseEvent event) {
        redireccionarHijo(rut.COMPONENTE_INICIAR_SESION);
    }

    @FXML
    private void paso_1(ActionEvent event) throws InterruptedException {
        //validamos datos 1
        Validacion curp = validar.curp(campo_curp.getText());
        if (curp.estado()) {
            Validacion existe = control.validarCurp(campo_curp.getText());
            if (existe.estado()) {
                controlarVisibilidad();

            } else {
                error_curp.setText(existe.mensaje());
            }
        } else {
            error_curp.setText(curp.mensaje());
        }
    }

    @FXML
    private void paso_2(ActionEvent event) throws InterruptedException {
        //validamos datos 1
        Validacion codigo = validar.codigo(campo_codigo.getText());
        if (codigo.estado()) {
            Validacion correcto = control.validarCodigo(campo_codigo.getText());

            if (correcto.estado()) {
                controlarVisibilidad();
            } else {
                error_codigo.setText(correcto.mensaje());
            }
        } else {
            //si sale mal
            error_codigo.setText(codigo.mensaje());
        }
    }

    @FXML
    private void paso_3(ActionEvent event) throws InterruptedException {
        //validamos datos 1
        Validacion contrasena = validar.contrasena(campo_contrasena.getText());
        Validacion confirmar_contrasena = validar.confirmarContrasena(campo_contrasena.getText() ,campo_confirmar_contrasena.getText());
        if (contrasena.estado() && confirmar_contrasena.estado()) {
            Validacion cambiado = control.cambiarContrasena(campo_curp.getText() ,campo_codigo.getText() ,campo_contrasena.getText());
            if (cambiado.estado()) {

            } else {
                error_contrasena.setText(cambiado.mensaje());
            }
            //si todo va bien
            //ir al home
        } else {
            //si sale mal
            error_contrasena.setText(contrasena.mensaje());
            error_confirmar_contrasena.setText(confirmar_contrasena.mensaje());
        }
    }

    private void controlarVisibilidad() {
        control.cambiarVisibilidad(datos_paso_1 ,false);
        control.cambiarVisibilidad(btn_paso_1 ,false);
        control.cambiarVisibilidad(datos_paso_2 ,false);
        control.cambiarVisibilidad(btn_paso_2 ,false);
        control.cambiarVisibilidad(datos_paso_3 ,false);
        control.cambiarVisibilidad(btn_paso_3 ,false);

        control.instrucciones();
        texto_instruccion.setText(control.getInstruccion());

        switch (control.getPaso()) {
            case 1:
                control.cambiarVisibilidad(datos_paso_1 ,true);
                control.cambiarVisibilidad(btn_paso_1 ,true);
                control.siguientePaso();
                break;
            case 2:
                control.cambiarVisibilidad(datos_paso_2 ,true);
                control.cambiarVisibilidad(btn_paso_2 ,true);
                control.siguientePaso();
                break;
            case 3:
                control.cambiarVisibilidad(datos_paso_3 ,true);
                control.cambiarVisibilidad(btn_paso_3 ,true);
            default:
                break;
        }
    }

    @FXML
    private void redireccionarHijo(String nuevaRuta) {
        cambiarControlador.set(nuevaRuta);
    }

}
