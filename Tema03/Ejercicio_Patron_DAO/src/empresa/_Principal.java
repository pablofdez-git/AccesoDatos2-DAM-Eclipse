package empresa;

import java.util.Scanner;

import empresa.utilities.EmpleadoUtilities;
import empresa.utilities.OficinaUtilities;
import conexion.ConexionBD;

public class _Principal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		if (ConexionBD.getInstanciaConexion().getConexion() == null) {
		    System.out.println("No se ha podido conectar a la base de datos.");
		    return;
		}
		String opcion;

		do {
			System.out.println();
			System.out.println("========== MENÚ EMPRESA ==========");
			System.out.println(" 1. Listar todos los empleados");
			System.out.println(" 2. Listar todas las oficinas");
			System.out.println(" 3. Listar oficinas de una ciudad");
			System.out.println(" 4. Listar empleados entre dos edades");
			System.out.println(" 5. Insertar un nuevo empleado");
			System.out.println(" 6. Cambiar empleados de oficina");
			System.out.println(" 7. Eliminar un empleado");
			System.out.println(" 8. Listar oficinas con superficie mayor que...");
			System.out.println(" 9. Modificar ciudad y ventas de oficinas");
			System.out.println("10. Número de empleados en una ciudad");
			System.out.println(" 0. Salir");
			System.out.print("Elige una opción: ");
			opcion = sc.nextLine().trim();
			System.out.println();

			switch (opcion) {
				case "1": EmpleadoUtilities.listarEmpleados(); break;
				case "2": OficinaUtilities.listarOficinas(); break;
				case "3": OficinaUtilities.listarOficinasCiudad(sc); break;
				case "4": EmpleadoUtilities.listarEmpleadosEntreEdades(sc); break;
				case "5": EmpleadoUtilities.crearNuevoEmpleado(sc); break;
				case "6": EmpleadoUtilities.cambioOficina(sc); break;
				case "7": EmpleadoUtilities.eliminarEmpleado(sc); break;
				case "8": OficinaUtilities.listarOficinasSuperficieMayor(sc); break;
				case "9": OficinaUtilities.modificarOficinas(sc); break;
				case "10": EmpleadoUtilities.contarEmpleadosCiudad(sc); break;
				case "0": System.out.println("Saliendo..."); ConexionBD.getInstanciaConexion().desconectar(); break;
				default: System.out.println("Opción no válida");
			}
		} while (!opcion.equals("0"));
		sc.close();
	}

}