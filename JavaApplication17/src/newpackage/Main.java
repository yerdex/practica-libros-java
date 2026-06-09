/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newpackage;
import java.util.ArrayList; 
import java.util.InputMismatchException; 
import java.util.Scanner; 
/**
 *
 * @author USER
 */
public class Main {
    // ---------------------------------------------------------------------
    // RELACIÓN BINARIA: La clase Main tiene una relación estructural con 
    // la clase Habitacion, administrando múltiples (*) instancias de ella.
    // ---------------------------------------------------------------------
    private static ArrayList<Habitacion> listaHabitaciones = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerOpcion();
            procesarOpcion(opcion);
        } while (opcion != 0);
        
        System.out.println("\n¡Gracias por usar el sistema de Gestión del Hotel Paraíso! Hasta luego.");
        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n============== SISTEMA DE GESTIÓN DE RESERVAS ==============");
        System.out.println("1. Agregar habitación Simple   2. Agregar habitación Doble");
        System.out.println("3. Agregar Suite               4. Listar todas las habitaciones");
        System.out.println("5. Calcular ingreso potencial  6. Buscar habitación por número");
        System.out.println("7. Cambiar estado (D/R)        8. Ver ocupación (porcentaje)");
        System.out.println("9. CONECTAR DOS HABITACIONES (Relación Reflexiva)");
        System.out.println("0. Salir");
        System.out.print("Elija una opción: ");
    }

    private static void procesarOpcion(int opcion) {
        switch (opcion) {
            case 1 -> agregarSimple();
            case 2 -> agregarDoble();
            case 3 -> agregarSuite();
            case 4 -> listarHabitaciones();
            case 5 -> calcularIngresoPotencial();
            case 6 -> buscarHabitacion();
            case 7 -> cambiarEstado();
            case 8 -> verOcupacion();
            case 9 -> conectarHabitaciones(); // Caso de estudio: Relación Reflexiva
            case 0 -> {}
            default -> System.out.println(" Opción inválida. Intente nuevamente.");
        }
    }

    // Desarrollo del Caso Práctico: Configuración de la Relación Reflexiva
    private static void conectarHabitaciones() {
        System.out.println("\n--- VINCULAR HABITACIONES CONECTADAS (REFLEXIVA) ---");
        int num1 = leerEntero("Ingrese el número de la primera habitación: ");
        Habitacion hab1 = buscarPorNumero(num1);

        int num2 = leerEntero("Ingrese el número de la segunda habitación (contigua): ");
        Habitacion hab2 = buscarPorNumero(num2);

        if (hab1 == null || hab2 == null) {
            System.out.println(" Error: Una o ambas habitaciones no existen en el sistema.");
            return;
        }
        if (num1 == num2) {
            System.out.println(" Error: No se puede conectar una habitación consigo misma.");
            return;
        }

        // Asignación cruzada en memoria (establece el enlace reflexivo bidireccional)
        hab1.setHabitacionConectada(hab2);
        hab2.setHabitacionConectada(hab1);

        System.out.printf(" ¡Éxito! La habitación %d y la habitación %d ahora están conectadas internamente.%n", num1, num2);
    }

    // --- MÉTODOS DE SOPORTE, LECTURA Y VALIDACIÓN ---
    private static int leerOpcion() {
        try {
            int op = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer
            return op;
        } catch (InputMismatchException e) {
            scanner.nextLine(); // Limpiar buffer ante error
            return -1;
        }
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                int valor = scanner.nextInt();
                scanner.nextLine();
                return valor;
            } catch (InputMismatchException e) {
                System.out.println(" Error: Debe ingresar un número entero válido.");
                scanner.nextLine();
            }
        }
    }

    private static double leerDouble(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                double valor = scanner.nextDouble();
                scanner.nextLine();
                return valor;
            } catch (InputMismatchException e) {
                System.out.println(" Error: Ingrese un valor numérico (use punto decimal).");
                scanner.nextLine();
            }
        }
    }

    private static boolean leerBoolean(String mensaje) {
        System.out.print(mensaje + " (S/N): ");
        String respuesta = scanner.nextLine().trim().toUpperCase();
        return respuesta.equals("S") || respuesta.equals("SI");
    }

    private static Habitacion buscarPorNumero(int numero) {
        for (Habitacion h : listaHabitaciones) {
            if (h.getNumero() == numero) {
                return h;
            }
        }
        return null;
    }

    private static boolean existeNumero(int numero) {
        if (buscarPorNumero(numero) != null) {
            System.out.println(" Error: Ya existe una habitación registrada con ese número.");
            return true;
        }
        return false;
    }

    // --- MÉTODOS DE NEGOCIO ---
    private static void agregarSimple() {
        System.out.println("\n--- REGISTRO HABITACIÓN SIMPLE ---");
        int n = leerEntero("Número de habitación: ");
        if (existeNumero(n)) return;
        double p = leerDouble("Precio por noche (S/): ");
        boolean v = leerBoolean("¿Tiene ventana?");
        
        listaHabitaciones.add(new HabitacionSimple(n, p, v));
        System.out.println(" Habitación Simple añadida correctamente.");
    }

    private static void agregarDoble() {
        System.out.println("\n--- REGISTRO HABITACIÓN DOBLE ---");
        int n = leerEntero("Número de habitación: ");
        if (existeNumero(n)) return;
        double p = leerDouble("Precio por noche (S/): ");
        boolean vm = leerBoolean("¿Vista al mar?");
        
        listaHabitaciones.add(new HabitacionDoble(n, p, vm));
        System.out.println(" Habitación Doble añadida correctamente.");
    }

    private static void agregarSuite() {
        System.out.println("\n--- REGISTRO SUITE ---");
        int n = leerEntero("Número de habitación: ");
        if (existeNumero(n)) return;
        double p = leerDouble("Precio por noche (S/): ");
        int nh = leerEntero("Número de ambientes/habitaciones internas: ");
        boolean j = leerBoolean("¿Tiene Jacuzzi?");
        
        try {
            listaHabitaciones.add(new Suite(n, p, nh, j));
            System.out.println(" Suite añadida correctamente.");
        } catch (IllegalArgumentException e) {
            System.out.println(" Error de validación: " + e.getMessage());
        }
    }

    private static void listarHabitaciones() {
        if (listaHabitaciones.isEmpty()) {
            System.out.println("\n No hay habitaciones registradas en el hotel.");
            return;
        }
        imprimirCabeceraTabla();
        for (Habitacion h : listaHabitaciones) {
            h.mostrarInformacion();
        }
        imprimirPieTabla();
        System.out.println("Total de habitaciones en el sistema: " + listaHabitaciones.size());
    }

    private static void calcularIngresoPotencial() {
        double total = 0;
        int disponibles = 0;
        for (Habitacion h : listaHabitaciones) {
            if (h.getEstado().equals("DISPONIBLE")) {
                total += h.getPrecioPorNoche();
                disponibles++;
            }
        }
        System.out.printf("\n Ingreso potencial diario (habitaciones disponibles): S/ %.2f (De %d habitaciones disponibles)%n", total, disponibles);
    }

    private static void buscarHabitacion() {
        int n = leerEntero("\n Ingrese el número de habitación a buscar: ");
        Habitacion h = buscarPorNumero(n);
        if (h == null) {
            System.out.println(" No se encontró ninguna habitación con el número: " + n);
            return;
        }
        System.out.println("\n Resultados de la búsqueda:");
        imprimirCabeceraTabla();
        h.mostrarInformacion();
        imprimirPieTabla();
    }

    private static void cambiarEstado() {
        int n = leerEntero("\n Ingrese el número de habitación para modificar estado: ");
        Habitacion h = buscarPorNumero(n);
        if (h == null) {
            System.out.println(" Habitación no encontrada.");
            return;
        }
        String estadoAnterior = h.getEstado();
        String nuevoEstado = estadoAnterior.equals("DISPONIBLE") ? "RESERVADA" : "DISPONIBLE";
        h.setEstado(nuevoEstado);
        System.out.printf(" Estado actualizado para la habitación %d: %s ➔ %s%n", n, estadoAnterior, nuevoEstado);
    }

    private static void verOcupacion() {
        if (listaHabitaciones.isEmpty()) {
            System.out.println("\n No hay datos para procesar la ocupación.");
            return;
        }
        int total = listaHabitaciones.size();
        int reservadas = 0;
        for (Habitacion h : listaHabitaciones) {
            if (h.getEstado().equals("RESERVADA")) reservadas++;
        }
        double porcentaje = (reservadas * 100.0) / total;
        System.out.println("\n REPORTE DE OCUPACIÓN:");
        System.out.printf("• Total habitaciones : %d%n", total);
        System.out.printf("• Reservadas         : %d (%.1f%%)%n", reservadas, porcentaje);
        System.out.printf("• Disponibles        : %d (%.1f%%)%n", total - reservadas, 100.0 - porcentaje);
    }

    private static void imprimirCabeceraTabla() {
        System.out.println("┌──────┬────────────┬──────────────┬──────────────┬────────┬────────────────────────────────┐");
        System.out.printf("│ N°   │ Tipo       │ Precio/Noche │ Estado       │ Cap.   │ Detalles / Relación Reflexiva  │%n");
        System.out.println("├──────┼────────────┼──────────────┼──────────────┼────────┼────────────────────────────────┤");
    }

    private static void imprimirPieTabla() {
        System.out.println("└──────┴────────────┴──────────────┴──────────────┴────────┴────────────────────────────────┘");
    }
}