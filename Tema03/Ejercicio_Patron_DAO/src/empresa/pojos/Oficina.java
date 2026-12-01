package empresa.pojos;

public class Oficina {
	
	private final int TAM_CIUDAD = 30;
	
	private int oficina;
	private String ciudad;
	private int superficie;
	private double ventas;
	
	public Oficina(int oficina, String ciudad, int superficie, double ventas) {
		this.oficina = oficina;
		setCiudad(ciudad);
		this.superficie = superficie;
		this.ventas = ventas;
	}

	public int getOficina() {
		return oficina;
	}

	public void setOficina(int oficina) {
		this.oficina = oficina;
	}

	public String getCiudad() {
		return ciudad;
	}

	public void setCiudad(String ciudad) {
		if (ciudad != null) {
            this.ciudad = ciudad.substring(0, Math.min(TAM_CIUDAD, ciudad.length()));
        } else {
            this.ciudad = "";
        }
	}

	public int getSuperficie() {
		return superficie;
	}

	public void setSuperficie(int superficie) {
		this.superficie = superficie;
	}

	public double getVentas() {
		return ventas;
	}

	public void setVentas(double ventas) {
		this.ventas = ventas;
	}

	@Override
	public String toString() {
		return String.format("Oficina %-3d | %-12s | %4d m² | Ventas: %10.2f €%n",
				oficina, ciudad, superficie, ventas);
	}
	
	
	
	
	
	
	

}
