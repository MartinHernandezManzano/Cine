public class SalaCine {
    //constantes capacidad y horarios
    private static final int CAPACIDAD = 50;
    private static final String[] HORARIOS = {"mañana", "tarde"};

    //matriz: [horario][asiento]
    //Fila 0 = mañana, Fila 1 = tarde
    //Columnas 1-50 = asientos
    private Proyeccion[][] asientos;

    public SalaCine() {
        // 2 filas (horarios) x 51 columnas (asientos 0-50)
        asientos = new Proyeccion[2][CAPACIDAD +1];
    }

    //método auxiliar para convertir horario en índice
    private int horarioAIndice(String horario){
        if(horario.equals("mañana")){
            return 0;
        } else if(horario.equals("tarde")){
            return 1;
        }
        return -1;
    }

    //método para inicializar la sala
    public void inicializarSala(){

        //bucle para cada horario(0: mañana, 1: tarde)
        for (int h = 0; h < 2; h++){
            //bucle para cada asiento (1-50)
            for (int a = 1; a <= CAPACIDAD; a++){
                asientos[h][a] = null;
            }
        }
        System.out.println("Sala inicializada con 50 vacantes en cada horario");
    }
    //metodo para consultar la disponibilidad
    public boolean consultarDisponibilidad(String horario, int asiento){
        //1. Validar horario
        int h = horarioAIndice(horario);
        if (h == -1){
            System.out.println("Horario no válido, seleccione mañana o tarde");
            return false;
        }

        //2. Validar el numero de asiento
        if(asiento <1 || asiento > CAPACIDAD){
            System.out.println("Asiento inválido, debe estar entre 1 y " + CAPACIDAD);
            return false;
        }

        //3. Consultar disponibilidad
        boolean disponible = asientos[h][asiento] == null;

        //4. Mostrar mensaje
        String estado = disponible ? "LIBRE" : "OCUPADO";
        System.out.println("Asiento " + asiento + " en horario " + horario + " : " + estado);

        //5. Retornar disponibilidad
        return disponible;
    }

    //método para registrar proyecciones
    public boolean registrarProyeccion(String horario, int asiento, Proyeccion proyeccion)
            throws AsientoNoDisponibleException {

        // 1. Validar horario
        int h = horarioAIndice(horario);
        if (h == -1) {
            System.out.println("✗ Horario inválido");
            return false;
        }

        // 2. Validar asiento
        if (asiento < 1 || asiento > CAPACIDAD) {
            System.out.println("✗ Asiento inválido");
            return false;
        }

        // 3. Verificar si el asiento está ocupado
        if (asientos[h][asiento] != null) {
            // LANZAR EXCEPCIÓN
            throw new AsientoNoDisponibleException(
                    "El asiento " + asiento + " en horario " + horario + " ya está ocupado"
            );
        }

        // 4. Registrar la proyección
        asientos[h][asiento] = proyeccion;
        return true;
    }

    //método que confirma la reserva
    public void confirmarReserva(String horario, int asiento){
        //1. Validar horario y asiento
        int h = horarioAIndice(horario);
        if (h == -1 || asiento < 1 || asiento > CAPACIDAD) {
            System.out.println("HOrario o asiento inválido");
            return;
        }
        //2. Obtener la proyección
        Proyeccion proyeccion = asientos[h][asiento];

        //3. Verificar que existe la reserva
        if (proyeccion == null) {
            System.out.println("No hay reserva en el asiento " + asiento + " para el horario " + horario);
            return;
        }
        //4. Determinar tipo
        String tipo = (proyeccion instanceof Proyeccion3D) ? "3D" : "Clásica";

        //5. Calcular precio
        double precio = proyeccion.calcularPrecio();

        //6. Mostrar el ticket
        System.out.println("\n" + "=".repeat(50));
        System.out.println("CONFIRMACIÓN DE RESERVA");
        System.out.println("=".repeat(50));
        System.out.println("Película: " + proyeccion.getNombre());
        System.out.println("Tipo: " + tipo);
        System.out.println("Horario: " + horario);
        System.out.println("Asiento: " + asiento);
        System.out.println("Precio: €" + String.format("%.2f", precio));
        System.out.println("=".repeat(50) + "\n");
    }

    //FUNCIONALIDAD EXTRA: CANCELAR RESERVA
    public boolean cancelarReserva(String horario, int asiento){
        //1. Validar horario y asiento
        int h = horarioAIndice(horario);
        if (h == -1 || asiento < 1 || asiento > CAPACIDAD) {
            System.out.println("✗ Horario o asiento inválido");
            return false;
        }

        //2. Verificar que existe una reserva
        if(asientos[h][asiento] == null) {
            System.out.println("No hay reserva para cancelar el asiento " + asiento + " para el horario " + horario);
            return false;
        }

        //3. Obtener info antes de cancelar
        String pelicula = asientos[h][asiento].getNombre();

        //4. Cancelar (liberar el asiento)
        asientos[h][asiento] = null;

        //5. Mensaje de confirmación
        System.out.println("Reserva cancelada: " + pelicula +
                            " - Asiento " + asiento + " (" + horario + ")");
        return true;
    }

    //FUNCIONALIDAD EXTRA: VER MAPA
    public void mostrarMapaSala(String horario) {
        // 1. Validar horario
        int h = horarioAIndice(horario);
        if (h == -1) {
            System.out.println("✗ Horario inválido");
            return;
        }

        // 2. Título
        System.out.println("\n--- MAPA DE SALA: " + horario.toUpperCase() + " ---");

        // 3. Mostrar asientos en filas de 10
        for (int fila = 0; fila < 5; fila++) {  // 5 filas (0-4)
            int inicio = fila * 10 + 1;  // 1, 11, 21, 31, 41
            int fin = inicio + 9;        // 10, 20, 30, 40, 50

            System.out.print("Asientos " + inicio + "-" + fin + ": ");

            // Mostrar cada asiento de la fila
            for (int a = inicio; a <= fin; a++) {
                if (asientos[h][a] == null) {
                    System.out.print("[L] ");  // Libre
                } else if (asientos[h][a] instanceof Proyeccion3D) {
                    System.out.print("[3] ");  // 3D
                } else {
                    System.out.print("[C] ");  // Clásica
                }
            }
            System.out.println();
        }

        // 4. Leyenda
        System.out.println("\nLeyenda: [L] = Libre, [C] = Clásica, [3] = 3D\n");
    }
}
