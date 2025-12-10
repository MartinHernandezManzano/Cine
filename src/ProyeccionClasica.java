public class ProyeccionClasica extends Proyeccion{
    //constructor
    public ProyeccionClasica(String nombre, double precioBase) {
        super(nombre, precioBase);
    }
    //sobrescribimos el metodo
    @Override
    public double calcularPrecio(){
        return precioBase;
    }
}
