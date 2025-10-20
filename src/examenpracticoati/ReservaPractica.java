package examenpracticoati;

import java.time.LocalDate;
import java.time.LocalTime;

public class ReservaPractica extends Reserva{
    private String Laboratorio;
    private String Software;
    private int numEstudiantes;

    public ReservaPractica(int id, Aula aula, LocalDate fecha, LocalTime horaInicio,
                          LocalTime horaFin, String responsable, String Laboratorio,
                          String Software, int numEstudiantes) {
        super(id, aula, fecha, horaInicio, horaFin, responsable);
        this.Laboratorio = Laboratorio;
        this.Software = Software;
        this.numEstudiantes = numEstudiantes;
    }

    @Override
    public boolean validar() throws Exception {
        super.validar();
        if (aula.getTipoAula() != TipoAula.Laboratorio) {
            throw new Exception("La reserva solo es válida para laboratorios.");
        }

        if (Laboratorio == null || Laboratorio.trim().isEmpty()) {
            throw new Exception("Debe especificar el laboratorio.");
        }

        if (numEstudiantes <= 0) {
            throw new Exception("El número de estudiantes debe ser mayor que cero.");
        }

        if (aula != null && numEstudiantes > aula.getCapacidad()) {
            throw new Exception("El número de estudiantes excede la capacidad del aula.");
        }

        return true;
    }

    @Override
    public String getTipoReserva() {
        return "Práctica";
    }

    @Override
    public String getDetallesEspecificos() {
        return String.format("Laboratorio: %s | Software: %s | Estudiantes: %d",
                Laboratorio, Software != null ? Software : "No especificado", numEstudiantes);
    }

    // Getters y Setters
    public String getLaboratorio() {
        return Laboratorio;
    }

    public void setLaboratorio(String Laboratorio) {
        this.Laboratorio = Laboratorio;
    }

    public String getSoftware() {
        return Software;
    }
    
    public void setSoftware(String Software) {
        this.Software = Software;
    }

    public int getNumEstudiantes() {
        return numEstudiantes;
    }

    public void setNumEstudiantes(int numEstudiantes) {
        this.numEstudiantes = numEstudiantes;
    }
}
