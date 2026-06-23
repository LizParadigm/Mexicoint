/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bylizzy.mexicoint.datos.cliente;

/**
 *
 * @author La rana
 */
import bylizzy.mexicoint.modulos.cliente.modelos.Movimientos;
import bylizzy.mexicoint.modulos.cliente.modelos.MovimientosProducto;
import bylizzy.mexicoint.modulos.cliente.modelos.MovimientosProductos;
import bylizzy.mexicoint.util.services.Crud;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Random;

public class SimulacionAPI {
    
    private Crud ruta= new Crud();
    
    public String generarCV(){
        String cvString="";
        
        Random r=new Random();
        for(int i=0;i<4;i++){
            cvString+=String.valueOf(r.nextInt(10));
        }
        return cvString;
    }
    
    public List<Movimientos> solicitarMovimientosProducto(int id ,int filtro) {
        String json = null;
        switch (filtro) {
            case 0:
                json = ruta.DATOS_MOVIMIENTOS_TODOS_PRODUCTOS;
                break;
            case 1:
                json = ruta.DATOS_MOVIMIENTOS_INGRESOS_PRODUCTOS;
                break;
            case 2:
                json = ruta.DATOS_MOVIMIENTOS_GASTOS_PRODUCTOS;
                break;
            default:
                json = ruta.DATOS_MOVIMIENTOS_TODOS_PRODUCTOS;
                break;
        }

        try {
            //creamos responseDTO vacio
            InputStream input = SimulacionAPI.class.getResourceAsStream(json);

            ObjectMapper mapper = new ObjectMapper();
            MovimientosProductos response = mapper.readValue(input ,MovimientosProductos.class);

            //lee el json fake api
            for (MovimientosProducto p : response.getProductos()) {
                //selecciona el registro de id que se pide
                if (p.getId() == id) {
                    System.out.println("solicitarMovimientosProducto. id: " + id + " producto por retornar: ");
                    System.out.println(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(p));
                    //guarda en responseDTO
                    return p.getMovimientos();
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
}
