package instituto.pojos;

public class Curso {
	
	private final int TAM_NOMBRE = 30;
    private final int TAM_TUTOR = 40;

    /*
     * ATRIBUTOS
     */
    private int idCurso;
    private String nombre;
    private String tutor;

    /*
     * CONSTRUCTORES
     */
    public Curso(int idCurso, String nombre, String tutor) {
        this.idCurso = idCurso;
        setNombre(nombre);
        setTutor(tutor);
    }

    public Curso(String nombre, String tutor) {
        setNombre(nombre);
        setTutor(tutor);
    }

    /*
     * GETTERS Y SETTERS
     */
    public int getIdCurso() {
        return idCurso;
    }

    public void setIdCurso(int idCurso) {
        this.idCurso = idCurso;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre != null) {
            this.nombre = nombre.substring(0, Math.min(TAM_NOMBRE, nombre.length()));
        } else {
            this.nombre = "";
        }
    }

    public String getTutor() {
        return tutor;
    }

    public void setTutor(String tutor) {
        if (tutor != null) {
            this.tutor = tutor.substring(0, Math.min(TAM_TUTOR, tutor.length()));
        } else {
            this.tutor = "";
        }
    }

    @Override
    public String toString() {
        return "Curso [idCurso=" + idCurso + ", nombre=" + nombre + ", tutor=" + tutor + "]\n";
    }

}
