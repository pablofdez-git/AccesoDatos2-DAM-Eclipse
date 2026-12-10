package empresa.utilities;

import java.util.List;
import java.util.Scanner;

import empresa.daos.OficinaDAO;
import empresa.pojos.Oficina;

public class OficinaUtilities {

	private static OficinaDAO oficinaDao = new OficinaDAO();

	// Usado también desde EmpleadoUtilities para validar oficinas
	public static boolean existeOficina(int idOficina) {
		return oficinaDao.read(idOficina) != null;
	}

	// 2. Listado de todas las oficinas
	public static void listarOficinas() {
		mostrar(OficinaDAO.listaOficina(), "No hay oficinas registradas.");
	}

	// 3. Oficinas de una ciudad dada por el usuario
	public static void listarOficinasCiudad(Scanner sc) {
		System.out.print("Introduce la ciudad: ");
		String ciudad = sc.nextLine().trim();
		mostrar(OficinaDAO.listaOficinasCiudad(ciudad), "No hay oficinas en " + ciudad);
	}

	// 8. Oficinas con superficie mayor que la indicada
	public static void listarOficinasSuperficieMayor(Scanner sc) {
		int superficie = leerEntero(sc, "Superficie mínima (m²): ");
		mostrar(OficinaDAO.listaOficinasSuperficieMayor(superficie),
				"No hay oficinas con más de " + superficie + " m²");
	}

	// 9. Modificar la ciudad e incrementar las ventas de varias oficinas
	public static void modificarOficinas(Scanner sc) {
		int id = leerEntero(sc, "Identificador de la oficina (0 para terminar): ");

		while (id != 0) {
			Oficina oficina = oficinaDao.read(id);

			if (oficina == null) {
				System.out.println("No existe la oficina " + id);
			} else {
				System.out.print("Nueva ciudad: ");
				String ciudad = sc.nextLine().trim();
				double incremento = leerDouble(sc, "Incremento de ventas: ");

				oficina.setCiudad(ciudad);
				oficina.setVentas(oficina.getVentas() + incremento);

				if (oficinaDao.update(oficina)) {
					System.out.print("Oficina actualizada: " + oficina);
				} else {
					System.out.println("No se ha podido actualizar la oficina " + id);
				}
			}

			id = leerEntero(sc, "Identificador de la oficina (0 para terminar): ");
		}
	}

	/*
	 * MÉTODOS AUXILIARES
	 */

	private static void mostrar(List<Oficina> lista, String mensajeVacia) {
		if (lista.isEmpty()) {
			System.out.println(mensajeVacia);
		} else {
			for (Oficina o : lista) {
				System.out.print(o);
			}
		}
	}

	private static int leerEntero(Scanner sc, String mensaje) {
		while (true) {
			System.out.print(mensaje);
			try {
				return Integer.parseInt(sc.nextLine().trim());
			} catch (NumberFormatException ex) {
				System.out.println("Debes introducir un número entero.");
			}
		}
	}

	// Acepta coma o punto como separador decimal
	private static double leerDouble(Scanner sc, String mensaje) {
		while (true) {
			System.out.print(mensaje);
			try {
				return Double.parseDouble(sc.nextLine().trim().replace(',', '.'));
			} catch (NumberFormatException ex) {
				System.out.println("Debes introducir un número.");
			}
		}
	}

}