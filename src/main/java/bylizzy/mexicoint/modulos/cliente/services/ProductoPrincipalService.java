/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bylizzy.mexicoint.modulos.cliente.services;

import bylizzy.mexicoint.core.modelos.Controlador;
import bylizzy.mexicoint.datos.cliente.SimulacionAPI;
import bylizzy.mexicoint.modulos.cliente.modelos.Movimientos;
import bylizzy.mexicoint.modulos.cliente.modelos.ProductoDetallado;
import bylizzy.mexicoint.modulos.cliente.modelos.ProductosDetallados;
import bylizzy.mexicoint.util.services.Crud;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/**
 *
 * @author La rana
 */
public class ProductoPrincipalService extends Controlador{
    private ProductoDetallado producto;
    private String cv;
    private List<Movimientos> movimientosIngresos;
    private List<Movimientos> movimientosGastos;
    
    private Crud json=new Crud();
    private SimulacionAPI apiFalso=new SimulacionAPI();
    
    //solicita los datos del producto al que pertenece el id  y debe ser un producto del cliente.
    public void cargarProducto(int id) {
        this.producto = solicitarInfoProducto(id);
        System.out.println("cargarProducto. producto: ");
        System.out.println(this.producto);
        this.cargarMovimientos(1);
        this.cargarMovimientos(2);
    }
    
    public ProductoDetallado solicitarInfoProducto(int id){
        if (id < 0) {
            id = 1;
        }
        System.out.println(id);
        try {
            //creamos responseDTO vacio
            InputStream input = ProductoPrincipalService.class.getResourceAsStream(this.json.PRODUCTOS_DETALLADOS);
            ObjectMapper map = new ObjectMapper();
            ProductosDetallados response = map.readValue(input ,ProductosDetallados.class);
            //lee el json fake api
            for (ProductoDetallado p : response.getProductos()) {
                //selecciona el registro de id que se pide
                if (p.getId() == id) {
                    System.out.println("solicitarInfoProductoCrud. id: " + id + " producto por retornar: ");
                    System.out.println(map.writerWithDefaultPrettyPrinter().writeValueAsString(p));
                    //guarda en responseDTO
                    return p;
                }
            }
            //error
            return null;
            //si no hay nada en responseDTO
            //se retorna responseDTO con mensaje
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void cargarCV() {
        //this.cv = servidor.solicitarNuevoCV(this.producto.getId());
        this.cv= this.apiFalso.generarCV();
    }

    public void eliminarCV() {
        //servidor.solicitarEliminarCV(this.producto.getId());
        this.cv = "";
    }

    //solicitar los ultimos 7 movimientos del producto basado en el id del producto.
    public void cargarMovimientos(int filtro) {
        List<Movimientos> movimientos = this.apiFalso.solicitarMovimientosProducto(this.producto.getId() ,filtro);
        switch (filtro) {
            case 1:
                this.movimientosIngresos = movimientos;
                break;
            case 2:
                this.movimientosGastos = movimientos;
                break;
            default:
                break;

        }
        System.out.println("cargarMovimientos. producto y movimientos con filtro: " + filtro);
        System.out.println(movimientos.toString());

    }

    public ProductoDetallado getProducto() {
        return producto;
    }

    public List<Movimientos> getMovimientosIngresos() {
        return movimientosIngresos;
    }

    public List<Movimientos> getMovimientosGastos() {
        return movimientosGastos;
    }

    public String getCV() {
        if(this.cv!=""){
            
        return this.cv;
        }
        return "";
    }
}
