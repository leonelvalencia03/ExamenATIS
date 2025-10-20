package examenpracticoati;

import java.time.LocalDate;
import java.time.LocalTime;

public class ReservaClase extends Reserva {
    private String materia;
    private String grupo;
    private String profesor;

    public ReservaClase(int id, Aula aula, LocalDate fecha, LocalTime horaInicio,
                        LocalTime horaFin, String responsable, String materia,
                        String grupo, String profesor) {
        super(id, aula, fecha, horaInicio, horaFin, responsable);
        this.materia = materia;
        this.grupo = grupo;
        this.profesor = profesor;
    }

    @Override
    public boolean validar() throws Exception {
        super.validar();
        if (materia == null || materia.trim().isEmpty()) {
            throw new ReservaException("Debe especificar una materia");
        }

        if (grupo == null || grupo.trim().isEmpty()) {
            throw new ReservaException("Debe especificar un grupo");
        }

        if (profesor == null || profesor.trim().isEmpty()) {
            throw new ReservaException("Debe especificar un profesor");
        }

        return true;
    }

    @Override
    public String getTipoReserva(){
        return "Clase";
    }

    @Override
    public String getDetallesEspecificos(){
        return String.format("Materia: %s  |  Grupo: %s  |  Profesor: $s", materia, grupo, profesor);
    }

    public String getMateria() {
        return materia;
    }

    public void setMateria(String materia) {
        this.materia = materia;
    }

    public String getGrupo() {
        return grupo;
    }

    public void setGrupo(String grupo) {
        this.grupo = grupo;
    }
    
    public String getProfesor() {
        return profesor;
    }

    public void setProfesor(String profesor) {
        this.profesor = profesor;
    }
}
