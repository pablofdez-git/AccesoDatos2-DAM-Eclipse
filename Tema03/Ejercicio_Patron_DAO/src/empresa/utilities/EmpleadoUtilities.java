package empresa.utilities;

import java.util.List;
import java.util.Scanner;

import empresa.daos.EmpleadoDAO;
import empresa.pojos.Empleado;

public class EmpleadoUtilities {

	private static EmpleadoDAO empleadoDao = new EmpleadoDAO();

	// 1. Listado de todos los empleados
	public static void listarEmpleados() {
		List<Empleado> lista = EmpleadoDAO.listaEmpleados();
		if (lista.isEmpty()) {
			System.out.println("No hay empleados registrados.");
		} else {
			for (Empleado e : lista) {
				System.out.print(e);
			}
		}
	}

	// 4. Nombre y edad de los empleados entre una edad mínima y una máxima
	public static void listarEmpleadosEntreEdades(Scanner sc) {
		int min = leerEntero(sc, "Edad mínima: ");
		int max = leerEntero(sc, "Edad máxima: ");
		if (min > max) {
			int aux = min;
			min = max;
			max = aux;
		}

		List<Empleado> lista = empleadoDao.listEmpleadosEntreEdades(min, max);
		if (lista.isEmpty()) {
			System.out.println("No hay empleados con edad entre " + min + " y " + max);
		} else {
			for (Empleado e : lista) {
				System.out.printf("%-20s %3d años%n", e.getNombre(), e.getEdad());
			}
		}
	}

	// 5. Insertar un nuevo empleado
	public static void crearNuevoEmpleado(Scanner sc) {
		int numemp = leerEntero(sc, "Número de empleado (NUMEMP): ");

		if (empleadoDao.read(numemp) != null) {
			System.out.println("Ya existe un empleado con ese número de empleado");
			return;
		}

		System.out.print("Introduce el nombre: ");
		String nombre = sc.nextLine().trim();
		int edad = leerEntero(sc, "Introduce la edad: ");

		Integer oficina = leerOficinaOpcional(sc);
		while (oficina != null && !OficinaUtilities.existeOficina(oficina)) {
			System.out.println("La oficina " + oficina + " no existe en el sistema");
			oficina = leerOficinaOpcional(sc);
		}

		System.out.print("Introduce el puesto: ");
		String puesto = sc.nextLine().trim();

		Empleado e = new Empleado(numemp, nombre, edad, oficina, puesto);

		if (empleadoDao.create(e)) {
			System.out.println("Empleado insertado correctamente");
		} else {
			System.out.println("No se ha podido insertar el empleado");
		}
	}

	// 6. Cambiar todos los empleados de una oficina a otra
	public static void cambioOficina(Scanner sc) {
		int oficinaOg = leerEntero(sc, "Introduce la oficina de origen: ");
		while (!OficinaUtilities.existeOficina(oficinaOg)) {
			System.out.println("No existe la oficina de origen");
			oficinaOg = leerEntero(sc, "Introduce una oficina que exista: ");
		}

		int oficinaDt = leerEntero(sc, "Introduce la oficina de destino: ");
		while (!OficinaUtilities.existeOficina(oficinaDt)) {
			System.out.println("No existe la oficina de destino");
			oficinaDt = leerEntero(sc, "Introduce una oficina que exista: ");
		}
		
		if (oficinaOg == oficinaDt) {
		    System.out.println("La oficina de origen y destino son la misma");
		    return;
		}

		int cambiados = 0;
		for (Empleado e : EmpleadoDAO.listaEmpleados()) {
			if (e.getOficina() != null && e.getOficina() == oficinaOg) {
				e.setOficina(oficinaDt);
				if (empleadoDao.update(e)) {
					cambiados++;
				}
			}
		}

		System.out.println("Se han cambiado " + cambiados + " empleados de la oficina " + oficinaOg
				+ " a la oficina " + oficinaDt);
	}

	// 7. Eliminar un empleado por su número
	public static void eliminarEmpleado(Scanner sc) {
		int numemp = leerEntero(sc, "Introduce un número de empleado: ");

		if (empleadoDao.read(numemp) == null) {
			System.out.println("No existe un empleado con ese número de empleado");
			return;
		}

		if (empleadoDao.delete(numemp)) {
			System.out.println("El empleado " + numemp + " ha sido eliminado");
		} else {
			System.out.println("No se ha podido borrar el empleado con número " + numemp);
		}
	}

	// 10. Número de empleados que trabajan en una ciudad
	public static void contarEmpleadosCiudad(Scanner sc) {
		System.out.print("Introduce la ciudad: ");
		String ciudad = sc.nextLine().trim();

		int total = empleadoDao.contarEmpleadosCiudad(ciudad);
		System.out.println("En " + ciudad + " trabajan " + total + " empleados");
	}

	/*
	 * MÉTODOS AUXILIARES DE LECTURA
	 */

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

	// Devuelve null si el usuario deja la oficina en blanco
	private static Integer leerOficinaOpcional(Scanner sc) {
		while (true) {
			System.out.print("Oficina (deja en blanco si no tiene): ");
			String oficinaStr = sc.nextLine().trim();
			if (oficinaStr.isEmpty()) {
				return null;
			}
			try {
				return Integer.parseInt(oficinaStr);
			} catch (NumberFormatException ex) {
				System.out.println("Debes introducir un número entero.");
			}
		}
	}

}