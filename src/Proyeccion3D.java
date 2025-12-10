public class Proyeccion3D extends Proyeccion {

    private double recargo;
    //constructor
    public Proyeccion3D(String nombre, double precioBase, double recargo) {
        super(nombre, precioBase);
        this.recargo = recargo;
    }
    @Override
    public double calcularPrecio()
    {
        return precioBase + recargo;
    }
}
