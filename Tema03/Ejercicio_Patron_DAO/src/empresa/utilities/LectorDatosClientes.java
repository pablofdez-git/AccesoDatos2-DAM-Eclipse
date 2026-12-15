package empresa.utilities;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import empresa.pojos.Empleado;

public class LectorDatosClientes {

	public static List<Empleado> insertarDatosEmpleados(String nombreFichero, String separadorCampos) {
		List<Empleado> empleados = new ArrayList<>();

		try (BufferedReader br = new BufferedReader(new FileReader(nombreFichero, StandardCharsets.UTF_8))) {
			br.readLine();
			String linea;

			while ((linea = br.readLine()) != null) {
				if (linea.isBlank()) continue;

				String[] campos = linea.split(separadorCampos, -1);

				int numemp = Integer.parseInt(campos[0].trim());
				String nombre = textoONull(campos[1]);
				Integer edad = enteroONull(campos[2]);
				Integer oficina = enteroONull(campos[3]);
				String puesto = textoONull(campos[4]);

				empleados.add(new Empleado(numemp, nombre, edad, oficina, puesto));
			}
		} catch (IOException e) {
			System.out.println("Error al leer el fichero: " + e.getMessage());
		}

		return empleados;
	}

	private static String textoONull(String campo) {
		return campo.trim().isEmpty() ? null : campo.trim();
	}

	private static Integer enteroONull(String campo) {
		return campo.trim().isEmpty() ? null : Integer.parseInt(campo.trim());
	}
}