package examenpracticoati;

import java.time.LocalDate;
import java.time.LocalTime;

enum TipoEvento {
    CONFERENCIA, TALLER, REUNION
}

public class ReservaEvento extends Reserva{

    private TipoEvento tipoEvento;
    private int numeroParticipantes;
    private boolean requiereEquipoAV;

     public ReservaEvento(int id, Aula aula, LocalDate fecha, LocalTime horaInicio,
                        LocalTime horaFin, String responsable, TipoEvento tipoEvento,
                        int numeroParticipantes, boolean requiereEquipoAV) {
        super(id, aula, fecha, horaInicio, horaFin, responsable);
        this.tipoEvento = tipoEvento;
        this.numeroParticipantes = numeroParticipantes;
        this.requiereEquipoAV = requiereEquipoAV;
    }

    @Override
    public boolean validar() throws ReservaException, Exception {
        super.validar();

        if (tipoEvento == null) {
            throw new ReservaException("Debe especificar el tipo de evento.");
        }

        if (numeroParticipantes <= 0) {
            throw new ReservaException("El número de participantes debe ser a 0");
        }

        if (aula != null && numeroParticipantes > aula.getCapacidad()) {
            throw new ReservaException("El número de participantes excede la capacidad del aula.");
        }

        return true;
    }

    @Override
    public String getTipoReserva() {
        return "Evento";
    }

    @Override
    public String getDetallesEspecificos() {
        return String.format("Tipo: %s | Participantes: %d | Equipo AV: %s",
                tipoEvento, numeroParticipantes, requiereEquipoAV ? "Sí" : "No");
    }

    // Getters y Setters
    public TipoEvento getTipoEvento() {
        return tipoEvento;
    }

    public void setTipoEvento(TipoEvento tipoEvento) {
        this.tipoEvento = tipoEvento;
    }
    public int getNumeroParticipantes() {
        return numeroParticipantes;
    }

    public void setNumeroParticipantes(int numeroParticipantes) {
        this.numeroParticipantes = numeroParticipantes;
    }

    public boolean isRequiereEquipoAV() {
        return requiereEquipoAV;
    }
    public void setRequiereEquipoAV(boolean requiereEquipoAV) {
        this.requiereEquipoAV = requiereEquipoAV;
    }
}
