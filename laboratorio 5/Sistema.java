import java.util.ArrayList;
import java.util.List;

public class Sistema {
    private List<Paciente> listaPaciente;

    public Sistema() {
        this.listaPaciente = new ArrayList<>();
    }

    public void agregarPaciente(Paciente paciente) {
        listaPaciente.add(paciente);
    }

    public Paciente buscarPaciente(int id) {
        for (Paciente p : listaPaciente) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    public void agregarTratamiento(Paciente paciente, Tratamiento tratamiento) {
        paciente.getHistorial().agregarTratamiento(tratamiento);
    }

    public void agregarExamen(Paciente paciente, Examen examen) {
        paciente.getHistorial().agregarExamen(examen);
    }

    public void numeroPacientesTipoCancer() {
        for (Paciente.TipoCancer tipo : Paciente.TipoCancer.values()) {
            long count = listaPaciente.stream().filter(p -> p.getTipoCancer() == tipo).count();
            System.out.println(tipo + ": " + count);
        }
    }

    public void porcentajePacientesEnCadaEstado() {
        if (listaPaciente.isEmpty()) return;
        for (Paciente.EstadoActual estado : Paciente.EstadoActual.values()) {
            long count = listaPaciente.stream().filter(p -> p.getEstadoActual() == estado).count();
            double porc = (count * 100.0) / listaPaciente.size();
            System.out.println(estado + ": " + porc + "%");
        }
    }
}