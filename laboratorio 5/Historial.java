import java.util.ArrayList;
import java.util.List;

public class Historial {
    private List<Tratamiento> tratamientos;
    private List<Examen> examenes;

    public Historial() {
        this.tratamientos = new ArrayList<>();
        this.examenes = new ArrayList<>();
    }

    public void agregarTratamiento(Tratamiento tratamiento) {
        this.tratamientos.add(tratamiento);
    }

    public void agregarExamen(Examen examen) {
        this.examenes.add(examen);
    }

    public List<Tratamiento> getTratamientos() { return tratamientos; }
    public List<Examen> getExamenes() { return examenes; }
}
