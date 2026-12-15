package empresa.pojos;

public class Empleado {
	
	private final int TAM_NOMBRE = 30;
	private final int TAM_PUESTO = 30;
	
	private int numemp;
	private String nombre;
	private Integer edad;
	private Integer oficina;
	private String puesto;
	
	public Empleado(int numemp, String nombre, Integer edad, Integer oficina, String puesto) {
		this.numemp = numemp;
		setNombre(nombre);
		this.edad = edad;
		this.oficina = oficina;
		setPuesto(puesto);
	}

	public int getNumemp() {
		return numemp;
	}

	public void setNumemp(int numemp) {
		this.numemp = numemp;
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

	public Integer getEdad() {
		return edad;
	}

	public void setEdad(Integer edad) {
		this.edad = edad;
	}

	public Integer getOficina() {
		return oficina;
	}

	public void setOficina(Integer oficina) {
		this.oficina = oficina;
	}

	public String getPuesto() {
		return puesto;
	}

	public void setPuesto(String puesto) {
		if (puesto != null) {
            this.puesto = puesto.substring(0, Math.min(TAM_PUESTO, puesto.length()));
        } else {
            this.puesto = "";
        }
	}

	@Override
	public String toString() {
		String ofiStr = (oficina == null) ? "Sin oficina" : String.valueOf(oficina);
		return String.format("Empleado %-4d | %-20s | %3d años | Oficina: %-11s | %s%n",
				numemp, nombre, edad, ofiStr, puesto);
	}
	
	
	
	
	
	
	
	

}
