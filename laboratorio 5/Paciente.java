public class Paciente {
    public enum TipoCancer { Sarcoma, Leucemia, Linfoma }
    public enum EstadoActual { Tratamiento, Remision, Fallecido }

    private int id;
    private String nombre;
    private int edad;
    private char genero;
    private TipoCancer tipoCancer;
    private String etapa;
    private EstadoActual estadoActual;
    private Historial historial;

    public Paciente(int id, String nombre, int edad, char genero, TipoCancer tipoCancer, String etapa, EstadoActual estadoActual) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.genero = genero;
        this.tipoCancer = tipoCancer;
        this.etapa = etapa;
        this.estadoActual = estadoActual;
        this.historial = new Historial();
    }

    public int getId() { return id; }
    public TipoCancer getTipoCancer() { return tipoCancer; }
    public EstadoActual getEstadoActual() { return estadoActual; }
    public Historial getHistorial() { return historial; }

    @Override
    public String toString() {
        return "Paciente: " + nombre + 
               "\n  ID: " + id + 
               "\n  Edad: " + edad + 
               "\n  Género: " + genero + 
               "\n  Tipo de Cáncer: " + tipoCancer + 
               "\n  Etapa: " + etapa + 
               "\n  Estado: " + estadoActual + 
               "\n-----------------------";
    }
}