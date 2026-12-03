
package modelo;


public class AtraccionAcuatica extends Atraccion {
                private static final long serialVersionUID = 1L;
                private double profundidadMaxima;

    public AtraccionAcuatica(double profundidadMaxima, int idAtraccion, String nombre, int capacidadMaxima, double costoMantenimientoMensual, int anioInstalacion, Fabricante fabricante) {
        super(idAtraccion, nombre, capacidadMaxima, costoMantenimientoMensual, anioInstalacion, fabricante);
        this.profundidadMaxima = profundidadMaxima;
    }

    public double getProfundidadMaxima() {
        return profundidadMaxima;
    }
        @Override
    public String detalle() {
        return "Acuatica | Profundidad maxima:" + profundidadMaxima + "Metros";
}
}
