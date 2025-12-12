public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GESTIÓN DE CINE ===\n");

        // 1. Crear sala e inicializar
        SalaCine sala = new SalaCine();
        sala.inicializarSala();

        // 2. Crear proyecciones
        ProyeccionClasica pelicula1 = new ProyeccionClasica("El Padrino", 8.50);
        Proyeccion3D pelicula2 = new Proyeccion3D("Avatar", 10.00, 3.00);

        System.out.println("\n--- PELÍCULAS DISPONIBLES ---");
        System.out.println(pelicula1);
        System.out.println(pelicula2);

        // MOSTRAR MAPA INICIAL (todo libre)
        sala.mostrarMapaSala("mañana");
        sala.mostrarMapaSala("tarde");

        // 3. Registrar reservas
        System.out.println("\n--- REGISTRAR RESERVAS ---");
        try {
            sala.registrarProyeccion("mañana", 15, pelicula1);
            System.out.println("✓ Reservado: Asiento 15, mañana");

            sala.registrarProyeccion("tarde", 25, pelicula2);
            System.out.println("✓ Reservado: Asiento 25, tarde");

            // Más reservas para ver mejor el mapa
            sala.registrarProyeccion("mañana", 3, pelicula2);
            sala.registrarProyeccion("mañana", 30, pelicula1);

        } catch (AsientoNoDisponibleException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // MOSTRAR MAPA DESPUÉS DE RESERVAR
        sala.mostrarMapaSala("mañana");
        sala.mostrarMapaSala("tarde");

        // 4. Confirmar reservas
        System.out.println("\n--- CONFIRMAR RESERVAS ---");
        sala.confirmarReserva("mañana", 15);

        // 5. CANCELAR una reserva
        System.out.println("\n--- CANCELAR RESERVA ---");
        sala.cancelarReserva("mañana", 15);

        // MOSTRAR MAPA DESPUÉS DE CANCELAR
        sala.mostrarMapaSala("mañana");

        // 6. Verificar que está libre
        System.out.println("\n--- VERIFICAR DISPONIBILIDAD ---");
        sala.consultarDisponibilidad("mañana", 15);

        // 7. Intentar cancelar asiento ya libre (debe dar error)
        System.out.println("\n--- INTENTAR CANCELAR ASIENTO LIBRE ---");
        sala.cancelarReserva("mañana", 15);

        // 8. Volver a reservar el mismo asiento
        System.out.println("\n--- RESERVAR DE NUEVO ---");
        try {
            sala.registrarProyeccion("mañana", 15, pelicula2);
            System.out.println("✓ Asiento 15 reservado de nuevo");
            sala.confirmarReserva("mañana", 15);
        } catch (AsientoNoDisponibleException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // MOSTRAR MAPA FINAL
        System.out.println("\n--- ESTADO FINAL ---");
        sala.mostrarMapaSala("mañana");
        sala.mostrarMapaSala("tarde");
    }
}