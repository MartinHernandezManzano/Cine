public abstract class Proyeccion {
    //atributos
    protected String nombre;
    protected double precioBase;
    //constructor
    public Proyeccion(String nombre, double precioBase) {
        this.nombre = nombre;
        this.precioBase = precioBase;
    }
    //metodo calcularprecio
    abstract double calcularPrecio();
    //getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    @Override
    public String toString() {
        return nombre + " - Precio: €" + String.format("%.2f", calcularPrecio());
    }
}
