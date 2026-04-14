public class Hospital {
    public static void main(String[] args) {
        Sistema sistema = new Sistema();

        Paciente p1 = new Paciente(1, "Carlos Ruiz", 45, 'M', Paciente.TipoCancer.Sarcoma, "II", Paciente.EstadoActual.Tratamiento);
        Paciente p2 = new Paciente(2, "Maria Garcia", 34, 'F', Paciente.TipoCancer.Leucemia, "I", Paciente.EstadoActual.Remision);
        Paciente p3 = new Paciente(3, "Luis Rodriguez", 60, 'M', Paciente.TipoCancer.Linfoma, "IV", Paciente.EstadoActual.Tratamiento);
        Paciente p4 = new Paciente(4, "Ana Martinez", 29, 'F', Paciente.TipoCancer.Leucemia, "III", Paciente.EstadoActual.Tratamiento);
        Paciente p5 = new Paciente(5, "Jose Perez", 52, 'M', Paciente.TipoCancer.Sarcoma, "I", Paciente.EstadoActual.Fallecido);
        Paciente p6 = new Paciente(6, "Elena Gomez", 41, 'F', Paciente.TipoCancer.Linfoma, "II", Paciente.EstadoActual.Remision);

        sistema.agregarPaciente(p1);
        sistema.agregarPaciente(p2);
        sistema.agregarPaciente(p3);
        sistema.agregarPaciente(p4);
        sistema.agregarPaciente(p5);
        sistema.agregarPaciente(p6);

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
        System.out.println(p4);
        System.out.println(p5);
        System.out.println(p6);

        System.out.println("RESUMEN ESTADÍSTICO:");
        sistema.numeroPacientesTipoCancer();
        sistema.porcentajePacientesEnCadaEstado();
    }
}