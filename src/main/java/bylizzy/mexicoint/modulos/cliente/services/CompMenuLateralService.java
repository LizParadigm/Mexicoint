/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bylizzy.mexicoint.modulos.cliente.services;

import bylizzy.mexicoint.core.modelos.Controlador;
import bylizzy.mexicoint.modulos.cliente.modelos.Productos;
import bylizzy.mexicoint.modulos.cliente.modelos.ProductosSolicitables;
import bylizzy.mexicoint.util.services.Crud;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.io.InputStream;

/**
 *
 * @author La rana
 */
public class CompMenuLateralService extends Controlador {

    private Crud json;
    private Productos productos;
    private ProductosSolicitables productosSolicitables;

    public CompMenuLateralService() {
        this.productos = this.cargarProductos();
        this.productosSolicitables= this.cargarProductosDisponibles();
    }

    private Productos cargarProductos() {
        InputStream input = CompMenuLateralService.class.getResourceAsStream(this.json.PRODUCTOS);
        ObjectMapper map =new ObjectMapper();
        try {
            return map.readValue(input, Productos.class);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        return null;
    }

    private ProductosSolicitables cargarProductosDisponibles() {
        InputStream input = CompMenuLateralService.class.getResourceAsStream(this.json.PRODUCTOS_SOLICITABLES);
        ObjectMapper map=new ObjectMapper();
        try{
            return map.readValue(input,ProductosSolicitables.class);
        }catch(IOException e){
            e.printStackTrace();
        }
        return null;
    }

    public Productos getProductos() {
        return productos;
    }

    public ProductosSolicitables getProductosSolicitables() {
        return productosSolicitables;
    }
    
    

}
