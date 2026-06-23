/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bylizzy.mexicoint.modulos.autentificacion.services;

import bylizzy.mexicoint.core.modelos.Sesion;
import bylizzy.mexicoint.datos.autentificacion.AutentificacionApi;
import bylizzy.mexicoint.datos.autentificacion.dto.SolicitarAccesoResponseDTO;
import bylizzy.mexicoint.util.services.Sesion.SesionService;
import bylizzy.mexicoint.util.services.escena.CargaService;
import bylizzy.mexicoint.util.services.validaciones.ValidacionesService.Validacion;
import bylizzy.mexicoint.util.services.validaciones.ValidacionesService.Validacion2;
import com.fasterxml.jackson.core.JsonProcessingException;

/**
 *
 * @author La rana
 */
public class CompIniciarSesionService {

    public AutentificacionApi servidor = new AutentificacionApi();

    public Validacion2 entrar(String curp ,String contrasena) throws InterruptedException ,JsonProcessingException {
        //llama el api
        SolicitarAccesoResponseDTO dto = servidor.solicitarAcceso(curp ,contrasena);

        //dependiendo del mensaje del api, se asignaran los caracteres
        //si sale bien
        if (dto != null && dto.getToken() != null) {
            return new Validacion2(new Validacion(true ,"") ,new Validacion(true ,""));
        } //si la curp no se encontro en la base de datos
        //si la contrasena es incorrecta
        //otros errores: se muestra el mensaje del backend directamente en el campo curp
        else {
            return new Validacion2(new Validacion(false ,"Error desconocido.") ,new Validacion(false ,"Error desconocido."));
        }
    }

    public Validacion2 entrarcrud(String curp ,String contrasena) {
        boolean bCurp = false;
        String sCurp = "Error desconocido.";
        boolean bContra = false;
        String sContra = "Error desconocido.";

        switch (curp) {
            case "XXXXXXXXXXXXXXXXXX":
                if (contrasena.equals("Contrasena1@")) {
                    bCurp = true;
                    sCurp = "";

                    bContra = true;
                    sContra = "";

                    SesionService.IniciarSesion(new Sesion("tookeneishon" ,"12" ,"cliente"));
                } else {
                    sContra = "Contraseña incorrecta.";
                }
                break;
            case "CCCCCCCCCCCCCCCCCC":
                if (contrasena.equals("Contrasena2@")) {
                    bCurp = true;
                    sCurp = "";

                    bContra = true;
                    sContra = "";

                    SesionService.IniciarSesion(new Sesion("tookeneishon" ,"12" ,"ejecutivo"));
                } else {
                    sContra = "Contraseña incorrecta.";
                }
                break;
            case "VVVVVVVVVVVVVVVVVV":
                if (contrasena.equals("Contrasena3@")) {
                    bCurp = true;
                    sCurp = "";

                    bContra = true;
                    sContra = "";

                    SesionService.IniciarSesion(new Sesion("tookeneishon" ,"12" ,"administrador"));
                } else {
                    sContra = "Contraseña incorrecta.";
                }
                break;
            default:
                sCurp = "CURP no encontrada.";
                break;
        }

        return new Validacion2(new Validacion(bCurp ,sCurp) ,new Validacion(bContra ,sContra));
    }
    
}
