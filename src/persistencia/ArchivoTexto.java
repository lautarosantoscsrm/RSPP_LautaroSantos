
package persistencia;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import java.io.*;
import java.util.List;
import modelo.*;

public class ArchivoTexto { 
    public Fabricante[]
            cargarFabricantes() throws IOException{
                try (Reader lector = new FileReader("fabricantes.json")){
                    Fabricante[] fabricantes = new Gson().fromJson(lector,Fabricante[].class);
                    
                    if (fabricantes == null || fabricantes.length == 0){
                        throw new IOException("El archivo no contiene fabricantes");
                    }
                    return fabricantes;
                } catch (JsonParseException e){
                    throw new IOException("El archivo no es valido");
                }
            }
            public void exportar(List<Atraccion> atracciones)throws IOException{
                try(BufferedWriter escritor = new BufferedWriter(new FileWriter("alta_capacidad.txt"))){
                    for (Atraccion a : atracciones){
                        if(a.getCapacidadMaxima()> 50){
                        escritor.write(a.toString());
                        escritor.newLine();
                    }
                    }
                }
            }
            public String leerExportacion() throws IOException{
                StringBuilder texto = new StringBuilder();
                
                try(BufferedReader lector = new BufferedReader(new FileReader("alta_capacidad.txt"))){
                    String linea;
                    while((linea = lector.readLine())!= null){
                        texto.append(linea).append("\n");
                    }
                }
                return texto.toString();
            }
}
