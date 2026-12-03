
package modelo;

import java.io.Serializable;

public abstract class Atraccion implements Serializable {
        private static final long serialVersionUID = 1L;
        
        private final int idAtraccion;
        private String nombre;
        private int capacidadMaxima;
        private double costoMantenimientoMensual;
        private int anioInstalacion;
        private Fabricante fabricante;

    public Atraccion(int idAtraccion, String nombre, int capacidadMaxima, double costoMantenimientoMensual, int anioInstalacion, Fabricante fabricante) {
        this.idAtraccion = idAtraccion;
        this.nombre = nombre;
        this.capacidadMaxima = capacidadMaxima;
        this.costoMantenimientoMensual = costoMantenimientoMensual;
        this.anioInstalacion = anioInstalacion;
        this.fabricante = fabricante;
    }

    public int getIdAtraccion() {
        return idAtraccion;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public double getCostoMantenimientoMensual() {
        return costoMantenimientoMensual;
    }

    public int getAnioInstalacion() {
        return anioInstalacion;
    }

    public Fabricante getFabricante() {
        return fabricante;
    }
        
        public abstract String detalle();

    @Override
    public String toString() {
        return "ID: " + idAtraccion + " - " + nombre + "- Capacidad:" + capacidadMaxima + "- Mantenimiento mensual:" + costoMantenimientoMensual + "- Año:" + anioInstalacion + "Fabricante: " 
         + fabricante + " - " + detalle();       }
        
        
}
