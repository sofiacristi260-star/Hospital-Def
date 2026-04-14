public class Tratamiento {
    public enum NombreTratamiento { Quimioterapia, Radioterapia, Cirugia, Inmunoterapia }

    private int id;
    private NombreTratamiento nombreTratamiento;
    private int duracion;
    private String efectosSecundarios;

    public Tratamiento(int id, NombreTratamiento nombreTratamiento, int duracion, String efectosSecundarios) {
        this.id = id;
        this.nombreTratamiento = nombreTratamiento;
        this.duracion = duracion;
        this.efectosSecundarios = efectosSecundarios;
    }

    public float eficacia() {
        return 0.0f;
    }
}