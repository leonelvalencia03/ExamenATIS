/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package examenpracticoati;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author leova
 */
public class ExamenPracticoATI {
    private static Scanner sc = new Scanner(System.in);
    private static GestorReservas gestor = new GestorReservas();
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("════════════════════════════════════════════");
        System.out.println("   SISTEMA DE RESERVAS DE AULAS - ITCA      ");
        System.out.println("════════════════════════════════════════════\n");
        
        boolean salir = false;
        while (!salir) {
            mostrarMenuPrincipal();
            String opcion = sc.nextLine().trim();
            
            switch (opcion) {
                case "1":
                    menuGestionAulas();
                    break;
                case "2":
                    menuGestionReservas();
                    break;
                case "3":
                    menuReportes();
                    break;
                case "4":
                    menuPersistencia();
                    break;
                case "0":
                    System.out.println("\n¡Gracias por usar el Sistema de Reservas ITCA!");
                    System.out.println("Hasta luego 👋");
                    salir = true;
                    break;
                default:
                    System.out.println("❌ Opción no válida. Intenta de nuevo.");
                    break;
            }
        }
        sc.close();
    }
    // ========== MENÚ PRINCIPAL ==========
    private static void mostrarMenuPrincipal() {
        System.out.println("\n" + repeat("═", 45));
        System.out.println("              MENÚ PRINCIPAL");
        System.out.println(repeat("═", 45));
        System.out.println("1. Gestión de Aulas");
        System.out.println("2. Gestión de Reservas");
        System.out.println("3. Reportes");
        System.out.println("4. Persistencia (CSV)");
        System.out.println("0. Salir");
        System.out.println(repeat("═", 45));
        System.out.print("Selecciona una opción: ");
    }

    /**
     * Helper to repeat a string n times (compatible with older Java versions).
     */
    private static String repeat(String s, int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(s);
        }
        return sb.toString();
    }
    // ========== MENÚ DE GESTIÓN DE AULAS ==========
    private static void menuGestionAulas() {
        System.out.println("\n--- GESTIÓN DE AULAS ---");
        System.out.println("1. Registrar nueva aula");
        System.out.println("2. Listar todas las aulas");
        System.out.println("3. Buscar aula por ID");
        System.out.println("0. Volver al menú principal");
        System.out.print("Elige opción: ");
        String opcion = sc.nextLine().trim();
        try {
            switch (opcion) {
                case "1":
                    registrarAula();
                    break;
                case "2":
                    gestor.listarAulas();
                    break;
                case "3":
                    buscarAula();
                    break;
                case "0":
                    System.out.println("Volviendo al menú principal...");
                    break;
                default:
                    System.out.println("ERROR: Opción no válida.");
                    break;
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    private static void registrarAula() throws Exception {
        System.out.println("\n=== REGISTRAR NUEVA AULA ===");
        System.out.print("Nombre del aula: ");
        String nombre = sc.nextLine();
        
        System.out.print("Capacidad: ");
        int capacidad = Integer.parseInt(sc.nextLine());
        
        System.out.println("Tipos disponibles: Teorica, Laboratorio, Auditorio");
        System.out.print("Tipo de aula: ");
        String tipoStr = sc.nextLine();
        TipoAula tipo = TipoAula.valueOf(tipoStr);
        
        System.out.print("Equipamiento: ");
        String equipamiento = sc.nextLine();
        
        gestor.registrarAula(nombre, capacidad, tipo, equipamiento);
        System.out.println("Aula registrada exitosamente");
    }
    private static void buscarAula() {
        System.out.print("ID del aula: ");
        int id = Integer.parseInt(sc.nextLine());
        Aula aula = gestor.buscarAula(id);
        if (aula != null) {
            System.out.println("Aula encontrada:");
            System.out.println(aula);
        } else {
            System.out.println("Aula no encontrada");
        }
    }
    // ========== MENÚ DE GESTIÓN DE RESERVAS ==========
    private static void menuGestionReservas() {
        System.out.println("\n--- GESTIÓN DE RESERVAS ---");
        System.out.println("1. Registrar reserva de CLASE");
        System.out.println("2. Registrar reserva de EVENTO");
        System.out.println("3. Registrar reserva de PRÁCTICA");
        System.out.println("4. Listar todas las reservas");
        System.out.println("5. Buscar reserva por ID");
        System.out.println("6. Buscar reservas por responsable");
        System.out.println("7. Cancelar reserva");
        System.out.println("0. Volver al menú principal");
        System.out.print("Elige opción: ");
        String opcion = sc.nextLine().trim();
        try {
            switch (opcion) {
                case "1":
                    registrarReservaClase();
                    break;
                case "2":
                    registrarReservaEvento();
                    break;
                case "3":
                    registrarReservaPractica();
                    break;
                case "4":
                    gestor.listarReservas();
                    break;
                case "5":
                    buscarReserva();
                    break;
                case "6":
                    buscarPorResponsable();
                    break;
                case "7":
                    cancelarReserva();
                    break;
                case "0":
                    System.out.println("Volviendo al menú principal...");
                    break;
                default:
                    System.out.println("❌ Opción no válida.");
                    break;
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    private static void registrarReservaClase() throws Exception {
        System.out.println("\n=== REGISTRAR RESERVA DE CLASE ===");
        gestor.listarAulas();
        
        System.out.print("\nID del aula: ");
        int idAula = Integer.parseInt(sc.nextLine());
        
        System.out.print("Fecha (YYYY-MM-DD): ");
        LocalDate fecha = LocalDate.parse(sc.nextLine());
        
        System.out.print("Hora inicio (HH:MM): ");
        LocalTime horaInicio = LocalTime.parse(sc.nextLine());
        
        System.out.print("Hora fin (HH:MM): ");
        LocalTime horaFin = LocalTime.parse(sc.nextLine());
        
        System.out.print("Responsable: ");
        String responsable = sc.nextLine();
        
        System.out.print("Materia: ");
        String materia = sc.nextLine();
        
        System.out.print("Grupo: ");
        String grupo = sc.nextLine();
        
        System.out.print("Profesor: ");
        String profesor = sc.nextLine();
        
        gestor.registrarReservaClase(idAula, fecha, horaInicio, horaFin, 
                                    responsable, materia, grupo, profesor);
        System.out.println("Reserva de clase registrada exitosamente");
    }
    private static void registrarReservaEvento() throws Exception {
        System.out.println("\n=== REGISTRAR RESERVA DE EVENTO ===");
        gestor.listarAulas();
        
        System.out.print("\nID del aula: ");
        int idAula = Integer.parseInt(sc.nextLine());
        
        System.out.print("Fecha (YYYY-MM-DD): ");
        LocalDate fecha = LocalDate.parse(sc.nextLine());
        
        System.out.print("Hora inicio (HH:MM): ");
        LocalTime horaInicio = LocalTime.parse(sc.nextLine());
        
        System.out.print("Hora fin (HH:MM): ");
        LocalTime horaFin = LocalTime.parse(sc.nextLine());
        
        System.out.print("Responsable: ");
        String responsable = sc.nextLine();
        
        System.out.println("Tipos disponibles: CONFERENCIA, TALLER, REUNION");
        System.out.print("Tipo de evento: ");
        TipoEvento tipoEvento = TipoEvento.valueOf(sc.nextLine().toUpperCase());
        
        System.out.print("Número de participantes: ");
        int participantes = Integer.parseInt(sc.nextLine());
        
        System.out.print("¿Requiere equipo audiovisual? (true/false): ");
        boolean requiereAV = Boolean.parseBoolean(sc.nextLine());
        
        gestor.registrarReservaEvento(idAula, fecha, horaInicio, horaFin, 
                                     responsable, tipoEvento, participantes, requiereAV);
        System.out.println("✅ Reserva de evento registrada exitosamente");
    }
    private static void registrarReservaPractica() throws Exception {
        System.out.println("\n=== REGISTRAR RESERVA DE PRÁCTICA ===");
        gestor.listarAulas();
        
        System.out.print("\nID del aula (debe ser Laboratorio): ");
        int idAula = Integer.parseInt(sc.nextLine());
        
        System.out.print("Fecha (YYYY-MM-DD): ");
        LocalDate fecha = LocalDate.parse(sc.nextLine());
        
        System.out.print("Hora inicio (HH:MM): ");
        LocalTime horaInicio = LocalTime.parse(sc.nextLine());
        
        System.out.print("Hora fin (HH:MM): ");
        LocalTime horaFin = LocalTime.parse(sc.nextLine());
        
        System.out.print("Responsable: ");
        String responsable = sc.nextLine();
        
        System.out.print("Nombre del laboratorio: ");
        String laboratorio = sc.nextLine();
        
        System.out.print("Software requerido: ");
        String software = sc.nextLine();
        
        System.out.print("Número de estudiantes: ");
        int estudiantes = Integer.parseInt(sc.nextLine());
        
        gestor.registrarReservaPractica(idAula, fecha, horaInicio, horaFin, 
                                       responsable, laboratorio, software, estudiantes);
        System.out.println("Reserva de práctica registrada exitosamente");
    }
    private static void buscarReserva() {
        System.out.print("\nID de la reserva: ");
        int id = Integer.parseInt(sc.nextLine());
        Reserva reserva = gestor.buscarReserva(id);
        if (reserva != null) {
            System.out.println("Reserva encontrada:");
            System.out.println(reserva);
        } else {
            System.out.println("Reserva no encontrada");
        }
    }
    private static void buscarPorResponsable() {
        System.out.print("\nNombre del responsable a buscar: ");
        String texto = sc.nextLine();
        ArrayList<Reserva> encontradas = gestor.buscarReservasPorResponsable(texto);

        if (encontradas.isEmpty()) {
            System.out.println("No se encontraron reservas con ese responsable");
            return;
        } else {
            System.out.println("\n=== RESERVAS ENCONTRADAS ===");
            encontradas.forEach(System.out::println);
        }

        System.out.println("\nOpciones de reporte:");
        System.out.println("1. Top 3 aulas");
        System.out.println("2. Reporte por tipo de aula");
        System.out.println("3. Reporte por tipo de reserva");
        System.out.println("4. Todos los reportes");
        System.out.println("0. Volver al menú principal");
        System.out.print("Elige opción: ");
        String opcion = sc.nextLine().trim();
        switch (opcion) {
            case "1":
                gestor.reporteTop3Aulas();
                break;
            case "2":
                gestor.reportePorTipoAula();
                break;
            case "3":
                gestor.reportePorTipoReserva();
                break;
            case "4":
                gestor.reporteTop3Aulas();
                gestor.reportePorTipoAula();
                gestor.reportePorTipoReserva();
                break;
            case "0":
                System.out.println("Volviendo al menú principal...");
                break;
            default:
                System.out.println("❌ Opción no válida.");
                break;
        }
    }

    // Menú de reportes simple
    private static void menuReportes() {
        System.out.println("\n--- REPORTES ---");
        System.out.println("1. Top 3 aulas");
        System.out.println("2. Reporte por tipo de aula");
        System.out.println("3. Reporte por tipo de reserva");
        System.out.println("4. Mostrar todos los reportes");
        System.out.println("0. Volver al menú principal");
        System.out.print("Elige opción: ");
        String opcion = sc.nextLine().trim();
        switch (opcion) {
            case "1":
                gestor.reporteTop3Aulas();
                break;
            case "2":
                gestor.reportePorTipoAula();
                break;
            case "3":
                gestor.reportePorTipoReserva();
                break;
            case "4":
                gestor.reporteTop3Aulas();
                gestor.reportePorTipoAula();
                gestor.reportePorTipoReserva();
                break;
            case "0":
                System.out.println("Volviendo al menú principal...");
                break;
            default:
                System.out.println("Opción no válida.");
                break;
        }
    }

    // Menú de persistencia CSV simple
    private static void menuPersistencia() {
        System.out.println("\n--- PERSISTENCIA (CSV) ---");
        System.out.println("1. Guardar aulas a CSV");
        System.out.println("2. Cargar aulas desde CSV");
        System.out.println("0. Volver al menú principal");
        System.out.print("Elige opción: ");
        String opcion = sc.nextLine().trim();
        switch (opcion) {
            case "1":
                gestor.guardarAulasCSV();
                break;
            case "2":
                gestor.cargarAulasCSV();
                break;
            case "0":
                System.out.println("Volviendo al menú principal...");
                break;
            default:
                System.out.println("Opción no válida.");
                break;
        }
    }

    private static void cancelarReserva() {
    gestor.listarReservas();
    System.out.print("ID de la reserva a cancelar: ");
    int id = Integer.parseInt(sc.nextLine());
    try {
        gestor.cancelarReserva(id);
        System.out.println("Reserva cancelada exitosamente");
    } catch (Exception e) {
        System.out.println(" " + e.getMessage());
    }
}

}