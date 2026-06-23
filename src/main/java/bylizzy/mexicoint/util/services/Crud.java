/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bylizzy.mexicoint.util.services;

/**
 *
 * @author La rana
 */
public class Crud {
    private static String rut= "/bylizzy/mexicoint/modulos";
    private static String cliente="/cliente/data";
    
    public static String PRODUCTOS= rut+ cliente+"/productosPoseidos.json";
    public static String PRODUCTOS_SOLICITABLES= rut+cliente+"/productosSolicitables.json";
    public static String PRODUCTOS_DETALLADOS= rut+cliente+"/datosProducto.json";
    public static String DATOS_MOVIMIENTOS_INGRESOS_PRODUCTOS = rut+cliente+"/movimientosIngresosProducto.json";
    public static String DATOS_MOVIMIENTOS_GASTOS_PRODUCTOS = rut+cliente+"/movimientosGastosProducto.json";
    public static String DATOS_MOVIMIENTOS_TODOS_PRODUCTOS = rut+cliente+"/movimientosTodosProducto.json";
}
