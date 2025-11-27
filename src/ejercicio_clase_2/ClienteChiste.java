package ejercicio_clase_2;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class ClienteChiste {

	public static void main(String[] args) {
		RMIChistes funcion = null;
		int puerto = 5555;
		Scanner sc = new Scanner(System.in);
		System.out.println("Qué quieres pedirle al servidor? (Escribe un número)");
		System.out.println("1. Chiste");
		System.out.println("2. Número Random");
		int opcion = sc.nextInt();
		String nombreFuncion = "chiste";
		try {
			System.out.println("Localizando el registro de objetos remotos...");
			Registry registry = LocateRegistry.getRegistry("localhost", puerto);
			System.out.println("Obteniendo el stub del objeto remoto");
			funcion = (RMIChistes) registry.lookup(nombreFuncion);
		} catch (Exception e) {
			e.printStackTrace();
			System.exit(-1);
		}
		if (opcion == 1 && funcion != null) {
			System.out.println("Buscando chiste...");
			try {
				System.out.println(funcion.chiste());
			} catch (RemoteException e) {
				e.printStackTrace();
				System.exit(-1);
			}
		} else if (opcion == 2 && funcion != null) {
			int numStart = 0;
			int numEnd = 0;
			System.out.println("Número inicial: ");
			numStart = sc.nextInt();
			System.out.println("Número final: ");
			numEnd = sc.nextInt();
			try {
				System.out.println("Número random entre " + numStart + " y " + numEnd + ": "
						+ funcion.numRandom(numStart, numEnd));
			} catch (RemoteException e) {
				e.printStackTrace();
				System.exit(-1);
			}
		} else
			System.err.println("ERROR");
		sc.close();
	}
}
