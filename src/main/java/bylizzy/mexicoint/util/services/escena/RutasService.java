/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bylizzy.mexicoint.util.services.escena;

/**
 *
 * @author La rana
 */
public class RutasService {
    private static String rut="/bylizzy/mexicoint/modulos";
    
    private static String autentificacion= "/autentificacion/vista"; 
    private static String cliente="/cliente/vista";
    private static String ejecutivo="/ejecutivo/vista";
    private static String administrador="/administrador";
    
    private static String util = "/bylizzy/mexicoint/util/vista";
// MODULOS
    // AUTENTIFICACION
    public static String MODULO_AUTENTIFICACION = rut+autentificacion+"/paginaAutentificacion.fxml";
        //COMPONENTES
    public static String COMPONENTE_INICIAR_SESION = rut+autentificacion+"/compIniciarSesion.fxml";
    public static String COMPONENTE_RECUPERAR_CUENTA = rut+autentificacion+"/compRecuperarCuenta.fxml";
    public static String COMPONENTE_REGISTRAR_USUARIO = rut+autentificacion+"/compRegistrarUsuario.fxml";
    // CLIENTE
    public static String MODULO_CLIENTE = rut+cliente+"/moduloCliente.fxml";
        //PAGINAS
    public static String PAGINA_HOME_CLIENTE = rut+cliente+"/paginaHomeCliente.fxml";
            //COMPONENTE COMPUESTO
    public static String COMPONENTE_COMP_HOME_CLIENTE =rut+cliente+"/home.fxml";
            //COMPONENTES
    public static String COMPONENTE_MENU_LATERAL_CLIENTE= rut+cliente+"/compMenuLateral.fxml";
    public static String COMPONENTE_PRODUCTO_INFO=rut+cliente+"/productoPrincipal.fxml";
    // EJECUTIVO
    public static String MODULO_EJECUTIVO = rut+cliente+"/moduloEjecutivo.fxml";
        //PAGINAS
            //COMPONENTES
    // ADMINISTRADOR
    public static String MODULO_ADMINISTRADOR = rut+cliente+"/moduloAdministrador.fxml";
        //PAGINAS
            //COMPONENTES
    //COMPARTIDO ENTRE USUARIOS LOGEADOS
        //COMPONENTES
    public static String COMPONENTE_ENCABEZADO = util+"/compEncabezado.fxml";
    //CRUD
}
