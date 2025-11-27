package ejercicio_clase_2;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ClienteChiste {

	public static void main(String[] args) {
		RMIChistes chiste = null;
		int puerto = 5555;
		String nombreFuncion = "chiste";
		try {
			System.out.println("Localizando el registro de objetos remotos...");
			Registry registry = LocateRegistry.getRegistry("localhost", puerto);
			System.out.println("Obteniendo el stub del objeto remoto");
			chiste = (RMIChistes) registry.lookup(nombreFuncion);
		} catch (Exception e) {
			e.printStackTrace();
			System.exit(-1);
		}
		if (chiste != null) {
			System.out.println("Buscando chiste...");
			try {
				System.out.println(chiste.chiste());
			} catch (RemoteException e) {
				e.printStackTrace();
				System.exit(-1);
			}
		}
	}
}
