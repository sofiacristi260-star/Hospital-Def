import java.time.LocalDate;

public class Examen {
    public enum TipoExamen { Resonancia, Biopsia, Tomografia }

    private int id;
    private LocalDate fechaExamen;
    private TipoExamen tipoExamen;
    private String resultado;

    public Examen(int id, TipoExamen tipoExamen, String resultado) {
        this.id = id;
        this.tipoExamen = tipoExamen;
        this.resultado = resultado;
        this.fechaExamen = LocalDate.now();
    }
}