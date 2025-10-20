
package examenpracticoati;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

enum EstadoReserva{
    Activa, Cancelada
}

class ReservaException extends Exception{
    public ReservaException(String msg){
        super(msg);
    }
}


public abstract class Reserva implements validable {
    protected int id;
    protected Aula aula;
    protected LocalDate fecha;
    protected LocalTime horaInicio;
    protected LocalTime horaFin;
    protected String responsable;
    protected EstadoReserva estado;
    
    public Reserva(int id, Aula aula, LocalDate fecha, LocalTime horaInicio, LocalTime horaFin, String responsable){
        this.id = id;
        this.aula = aula;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.responsable = responsable;
        this.estado = EstadoReserva.Activa; //Por defecto el estado es activa
    }
    
    @Override
    public boolean validar() throws Exception {
        if (aula == null) {
            throw new ReservaException("Debe Especificar un aula");
        }

        if (fecha == null || fecha.isBefore(LocalDate.now())) {
            throw new ReservaException("La fecha debe ser una fecha actual o futura");
        }

        if (horaInicio == null || horaFin == null) {
            throw new ReservaException("Debe especificar una hora de inicio y una hora de fin");
        
        }

        if (!horaFin.isAfter(horaInicio)) {
            throw new ReservaException("La hora de fin debe ser posterior a la hora de inicio");
        }

        if (responsable == null || responsable.trim().isEmpty()) {
            throw new ReservaException("El responsable no puede estar vacío");
        }

        return true;
    }

    public abstract String getTipoReserva();
    public abstract String getDetallesEspecificos();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Aula getAula() {
        return aula;
    }

    public void setAula(Aula aula) {
        this.aula = aula;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public LocalTime getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(LocalTime horaFin) {
        this.horaFin = horaFin;
    }

    public String getResponsable() {
        return responsable;
    }

    public void setResponsable(String responsable) {
        this.responsable = responsable;
    }

    public EstadoReserva getEstado() {
        return estado;
    }

    public void setEstado(EstadoReserva estado) {
        this.estado = estado;
    }

    public boolean isActiva() {
        return estado == EstadoReserva.Activa;
    }

    public boolean tieneConflicto(Reserva otra) {
        if (!this.aula.equals(otra.aula) || !this.fecha.equals(otra.fecha)) {
            return false; // Diferente aula o fecha, no hay conflicto
        }

        return this.horaInicio.isBefore(otra.horaFin) && otra.horaInicio.isBefore(this.horaFin);
    }

    @Override
    public String toString() {
        DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return String.format("ID: %d | %s | %s | %s | %s-%s | Responsable: %s | Estado: %s | %s", 
                           id, 
                           getTipoReserva(), 
                           aula.getNombre(), 
                           fecha.format(formatoFecha),
                           horaInicio.toString(), 
                           horaFin.toString(), 
                           responsable, 
                           estado, 
                           getDetallesEspecificos());
    }
    // Método para convertir a CSV
    public String toCSV() {
        return String.format("%d,%s,%s,%s,%s,%s,%s,%s", 
                           id, 
                           getTipoReserva(),
                           aula.getId(), 
                           fecha.toString(), 
                           horaInicio.toString(), 
                           horaFin.toString(), 
                           responsable, 
                           estado);
    }

}
