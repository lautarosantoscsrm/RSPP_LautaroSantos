
package servicio;

import excepciones.ValidacionException;
import java.io.IOException;
import java.util.ArrayList;
import modelo.*;
import persistencia.Almacen;
import java.time.Year;

public class GestorAtracciones {
    private ArrayList<Atraccion> atracciones = new ArrayList<>();
    private Almacen <ArrayList<Atraccion>> almacen;

    public GestorAtracciones(Almacen<ArrayList<Atraccion>> almacen) {
        this.almacen = almacen;
    }
    
    public void cargar () throws IOException, ClassNotFoundException{
        ArrayList<Atraccion> datos = almacen.cargar();
        if (datos != null){
            atracciones = datos;
        }
    }
    public ArrayList<Atraccion> listar(){
        return new ArrayList<>(atracciones);
    }
    private int posicion(int id){
        for(int i = 0; i < atracciones.size(); i++){
            if(atracciones.get(i).getIdAtraccion() == id){
                return i;
            }
        }
        return -1;
    }
    private void validar(Atraccion a) throws ValidacionException{
       if (a == null){
           throw new
           ValidacionException("Falta ingresar una atraccion");
       }
       if (a.getIdAtraccion()<= 0 || a.getNombre() == null || a.getNombre().trim().isEmpty()|| a.getCapacidadMaxima( )<= 0 || Double.isFinite(a.getCostoMantenimientoMensual())|| a.getCostoMantenimientoMensual() < 0 || a.getAnioInstalacion()<= 0 || a.getAnioInstalacion()> Year.now().getValue() || a.getFabricante() == null){
           throw new ValidacionException("Completar los campos con valores validos");
       }
       if (a instanceof AtraccionMecanica){
           double velocidad = ((AtraccionMecanica)a).getVelocidadMaxima();
        
       
       if (! Double.isFinite(velocidad)|| velocidad <= 0){
           throw new ValidacionException("La velocidad debe ser mayor a 0");
       }
    }
    
     
        if(a instanceof AtraccionAcuatica){
            double profundidad = ((AtraccionAcuatica)a).getProfundidadMaxima();
        if(!Double.isFinite(profundidad)|| profundidad <= 0){
    throw new ValidacionException("La profundidad debe ser mayor a 0");
        
        
}
        }  
}
        public void agregar(Atraccion a) throws ValidacionException, IOException{
            validar(a);
            if(posicion(a.getIdAtraccion()) != -1){
                throw new ValidacionException("Id repetida");
            }
            ArrayList<Atraccion> copia = listar();
                copia.add(a);
                almacen.guardar(copia);
                atracciones = copia;
        }
        public void modificar(Atraccion a) throws ValidacionException, IOException{
            validar(a);
            int i = posicion(a.getIdAtraccion());
            if(i == -1){
                throw new ValidacionException("No existe esa atraccion");
            }
            ArrayList<Atraccion> copia = listar();
                
                copia.set(i, a);
                almacen.guardar(copia);
                atracciones = copia;
            
        }
        public void eliminar(Atraccion a) throws ValidacionException, IOException{
            int i = a == null ? -1: posicion(a.getIdAtraccion());
            if (i == -1){
                throw new ValidacionException("Selecciona una Atraccion");
                
            }
            ArrayList<Atraccion> copia = listar();
                
                copia.remove(i);
                almacen.guardar(copia);
                atracciones = copia;
    }
          public void guardar()throws IOException{
            almacen.guardar(atracciones);
        }
           public double costoTotal(){
            double total =0;
            for(Atraccion a : atracciones){
                total += a.getCostoMantenimientoMensual();
            }
            return total;
        }
    }



