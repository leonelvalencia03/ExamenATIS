package examenpracticoati;

import java.io.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Map;
import java.util.stream.Collectors;

public class GestorReservas {
    private ArrayList<Aula> aulas = new ArrayList<>();
    private ArrayList<Reserva> reservas = new ArrayList<>();
    private int siguienteIdAula = 1;
    private int siguienteIdReserva = 1;

    // ====== Gestión de Aulas ======

    public void registrarAula(String nombre, int capacidad, TipoAula tipo, String equipamiento) throws AulaException, Exception {
        Aula aula = new Aula(siguienteIdAula++, nombre, capacidad, tipo, equipamiento);
        aula.validar();
        aulas.add(aula);
    }

    public void listarAulas() {
        if (aulas.isEmpty()) {
            System.out.println("No hay aulas registradas.");
        } else {
            System.out.println("--- LISTADO DE AULAS ---");
            aulas.forEach(System.out::println);
        }
    }

    public Aula buscarAula(int id) {
        return aulas.stream().filter(a -> a.getId() == id).findFirst().orElse(null);
    }

    // ====== Gestión de Reservas ======
    
    public boolean estaDisponible(int aulaId, LocalDate fecha, LocalTime inicio, LocalTime fin) {
        return reservas.stream()
            .filter(r -> r.getEstado() == EstadoReserva.Activa)
            .filter(r -> r.getAula().getId() == aulaId)
            .filter(r -> r.getFecha().equals(fecha))
            .noneMatch(r -> inicio.isBefore(r.getHoraFin()) && fin.isAfter(r.getHoraInicio()));
    }

    public void registrarReservaClase(int aulaId, LocalDate fecha, LocalTime inicio, LocalTime fin,
                                     String responsable, String materia, String grupo, String profesor)
                                     throws ReservaException, Exception {
        Aula aula = buscarAula(aulaId);
        if (aula == null) throw new ReservaException("Aula no encontrada.");
        if (!estaDisponible(aulaId, fecha, inicio, fin)) throw new ReservaException("Aula no disponible en ese horario.");
        ReservaClase r = new ReservaClase(siguienteIdReserva++, aula, fecha, inicio, fin, responsable, materia, grupo, profesor);
        r.validar();
        reservas.add(r);
    }

    public void registrarReservaEvento(int aulaId, LocalDate fecha, LocalTime inicio, LocalTime fin,
                                      String responsable, TipoEvento tipoEvento, int participantes, boolean requiereAV)
                                      throws ReservaException, Exception {
        Aula aula = buscarAula(aulaId);
        if (aula == null) throw new ReservaException("Aula no encontrada.");
        if (!estaDisponible(aulaId, fecha, inicio, fin)) throw new ReservaException("Aula no disponible en ese horario.");
        ReservaEvento r = new ReservaEvento(siguienteIdReserva++, aula, fecha, inicio, fin, responsable, tipoEvento, participantes, requiereAV);
        r.validar();
        reservas.add(r);
    }

    public void registrarReservaPractica(int aulaId, LocalDate fecha, LocalTime inicio, LocalTime fin,
                                        String responsable, String laboratorio, String software, int estudiantes)
                                        throws ReservaException, Exception {
        Aula aula = buscarAula(aulaId);
        if (aula == null) throw new ReservaException("Aula no encontrada.");
        if (!estaDisponible(aulaId, fecha, inicio, fin)) throw new ReservaException("Aula no disponible en ese horario.");
        ReservaPractica r = new ReservaPractica(siguienteIdReserva++, aula, fecha, inicio, fin, responsable, laboratorio, software, estudiantes);
        r.validar();
        reservas.add(r);
    }

    public void listarReservas() {
        if (reservas.isEmpty()) {
            System.out.println("No hay reservas registradas.");
        } else {
            reservas.forEach(System.out::println);
        }
    }

    public Reserva buscarReserva(int id) {
        return reservas.stream().filter(r -> r.getId() == id).findFirst().orElse(null);
    }

    public void cancelarReserva(int id) throws ReservaException {
        Reserva r = buscarReserva(id);
        if (r == null) throw new ReservaException("Reserva no encontrada.");
        if (r.getEstado() != EstadoReserva.Activa) throw new ReservaException("Solo reservas activas pueden cancelarse.");
        r.setEstado(EstadoReserva.Cancelada);
    }

    public ArrayList<Reserva> buscarReservasPorResponsable(String texto) {
        return reservas.stream()
            .filter(r -> r.getResponsable().toLowerCase().contains(texto.toLowerCase()))
            .collect(Collectors.toCollection(ArrayList::new));
    }

    public void reporteTop3Aulas() {
        System.out.println("\n--- TOP 3 AULAS MÁS RESERVADAS ---");
        Map<Aula, Long> conteo = reservas.stream()
            .filter(r -> r.getEstado() == EstadoReserva.Activa)
            .collect(Collectors.groupingBy(Reserva::getAula, Collectors.counting()));

        conteo.entrySet().stream()
            .sorted(Map.Entry.<Aula, Long>comparingByValue().reversed())
            .limit(3)
            .forEach(e -> System.out.println(e.getKey().getNombre() + ": " + e.getValue() + " reservas"));
    }

    public void reportePorTipoAula() {
        System.out.println("\n--- OCUPACIÓN POR TIPO DE AULA ---");
        Map<TipoAula, Long> distribucion = reservas.stream()
            .filter(r -> r.getEstado() == EstadoReserva.Activa)
            .collect(Collectors.groupingBy(r -> r.getAula().getTipoAula(), Collectors.counting()));
        distribucion.forEach((tipo, cant) ->
            System.out.println(tipo + ": " + cant)
        );
    }

    public void reportePorTipoReserva() {
        System.out.println("\n--- DISTRIBUCIÓN POR TIPO DE RESERVA ---");
        reservas.stream()
            .filter(r -> r.getEstado() == EstadoReserva.Activa)
            .collect(Collectors.groupingBy(Reserva::getTipoReserva, Collectors.counting()))
            .forEach((tipo, cant) -> System.out.println(tipo + ": " + cant));
    }

    // ====== Persistencia CSV SOLO de AULAS ======
    
    public void guardarAulasCSV() {
        try (PrintWriter out = new PrintWriter(new FileWriter("aulas.csv"))) {
            aulas.forEach(a -> out.println(a.toCSV()));
            System.out.println("Aulas guardadas en aulas.csv");
        } catch (IOException ex) {
            System.out.println("Error al guardar aulas: " + ex.getMessage());
        }
    }

    public void cargarAulasCSV() {
        try (BufferedReader in = new BufferedReader(new FileReader("aulas.csv"))) {
            aulas.clear();
            String line;
            while ((line = in.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    aulas.add(Aula.fromCSV(line));
                }
            }
            if (!aulas.isEmpty()) {
                siguienteIdAula = aulas.stream().mapToInt(Aula::getId).max().getAsInt() + 1;
            }
            System.out.println("Aulas cargadas desde aulas.csv");
        } catch (IOException ex) {
            System.out.println("Error cargando aulas: " + ex.getMessage());
        }
    }
}