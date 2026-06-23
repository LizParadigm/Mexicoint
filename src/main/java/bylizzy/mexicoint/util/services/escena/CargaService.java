/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bylizzy.mexicoint.util.services.escena;

import bylizzy.mexicoint.util.services.Sesion.SesionService;

/**
 *
 * @author La rana
 */
public class CargaService {
    private static RutasService rut;
    
    public static String getModulo(){
        String rol = SesionService.getUsuario().getRol();
        switch (rol) {
            case "cliente":
                return rut.MODULO_CLIENTE;
            case "ejecutivo":
                return rut.MODULO_EJECUTIVO;
            case "administrador":
                return rut.MODULO_ADMINISTRADOR;
            default:
                System.out.println("error getMEnuLateral, rol no encontrado");
                return null;
        }
    }
}
