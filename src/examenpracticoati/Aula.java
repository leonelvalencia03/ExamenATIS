package examenpracticoati;

enum TipoAula{
    Teorica, Laboratorio, Auditorio
}

interface validable{
    boolean validar() throws Exception;
}

class AulaException extends Exception{
    public AulaException(String msg){
        super(msg);
    }
}


public class Aula implements validable{
    private int id;
    private String nombre;
    private int capacidad;
    private TipoAula tipoAula;
    private String Equipamiento;
    
    public Aula(int id, String nombre, int capacidad, TipoAula tipoAula, String Equipamiento){
        this.id = id;
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.tipoAula = tipoAula;
        this.Equipamiento = Equipamiento;
    }

    @Override
    public boolean validar() throws Exception {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new AulaException("El nombre del aula no puede estar vacío");
        }

        if (capacidad <= 0) {
            throw new AulaException("La capacidad del aula debe ser mayor que cero");
        }

        if (tipoAula == null) {
            throw new AulaException("El tipo de aula no puede ser nulo");
        }

        return true;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public TipoAula getTipoAula() {
        return tipoAula;
    }

    public void setTipoAula(TipoAula tipoAula) {
        this.tipoAula = tipoAula;
    }

    public String getEquipamiento() {
        return Equipamiento;
    }

    public void setEquipamiento(String Equipamiento) {
        this.Equipamiento = Equipamiento;
    }
    
    @Override
    public String toString() {
        return String.format("ID: %d  |  %s |  Capacidad: %d |  Equimamniento: %s", id, nombre, capacidad, Equipamiento);
    }

    public String toCSV(){
        return String.format("%d,%s,%d,%s,%s", id, nombre, capacidad, tipoAula, Equipamiento);
    }

    public static Aula fromCSV(String csvLine){
        String[] parts = csvLine.split(",");
        return new Aula(
            Integer.parseInt(parts[0]), 
            parts[1], 
            Integer.parseInt(parts[2]), 
            TipoAula.valueOf(parts[3]), 
            parts[4]);
    }
}
