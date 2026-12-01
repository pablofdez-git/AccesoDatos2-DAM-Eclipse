package instituto.pojos;

import java.sql.Date;

public class Alumno {

    private final int TAM_NOMBRE = 30;

    /*
     * ATRIBUTOS
     */
    private int num;
    private String nombre;
    private Date fnac;
    private Double media; 		// Wrapper Double para admitir NULL
    private int idCurso;

    /*
     * CONSTRUCTORES
     */
    public Alumno(int num, String nombre, Date fnac, Double media, int idCurso) {
        this.num = num;
        setNombre(nombre);
        this.fnac = fnac;
        this.media = media;
        this.idCurso = idCurso;
    }

    public Alumno(String nombre, Date fnac, Double media, int idCurso) {
        setNombre(nombre);
        this.fnac = fnac;
        this.media = media;
        this.idCurso = idCurso;
    }

    /*
     * GETTERS Y SETTERS
     */
    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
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

    public Date getFnac() {
        return fnac;
    }

    public void setFnac(Date fnac) {
        this.fnac = fnac;
    }

    public Double getMedia() {
        return media;
    }

    public void setMedia(Double media) {
        this.media = media;
    }

    public int getIdCurso() {
        return idCurso;
    }

    public void setIdCurso(int idCurso) {
        this.idCurso = idCurso;
    }

    @Override
    public String toString() {
        String notaStr = (media == null) ? "Sin calificar" : String.valueOf(media);
        return "Alumno [num=" + num + ", nombre=" + nombre + ", fnac=" + fnac + ", media=" + notaStr + ", idCurso=" + idCurso + "]\n";
    }
}
