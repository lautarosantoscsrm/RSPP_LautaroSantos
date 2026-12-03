
package modelo;


public class AtraccionMecanica extends Atraccion {
            private static final long serialVersionUID = 1L;
            
            private double velocidadMaxima;

    public AtraccionMecanica(int idAtraccion, String nombre,
        int capacidadMaxima, double costoMantenimientoMensual,
        int anioInstalacion, Fabricante fabricante,
        double velocidadMaxima) {
        super(idAtraccion, nombre, capacidadMaxima, costoMantenimientoMensual, anioInstalacion, fabricante);
        this.velocidadMaxima = velocidadMaxima;
    }

    public double getVelocidadMaxima() {
        return velocidadMaxima;
    }

    @Override
    public String detalle() {
        return "Mecanica | Velocidad maxima:" + velocidadMaxima + "km/h";
       
    }
    }
            

