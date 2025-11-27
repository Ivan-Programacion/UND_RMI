package ejercicio_clase_2;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.Random;

public class ServidorChiste implements RMIChistes {

	@Override
	public String chiste() throws RemoteException {
		ArrayList<String> chistes = new ArrayList<>();
		chistes.add("¿Qué le dice un bit al otro? Nos vemos en el bus.");
		chistes.add("Error 404: chiste no encontrado.");
		chistes.add("¿Por qué los programadores confunden Halloween y Navidad? Porque OCT 31 == DEC 25.");
		Random chisteRandom = new Random();
		return chistes.get(chisteRandom.nextInt(chistes.size()));
	}

	@Override
	public int numRandom(int start, int end) throws RemoteException {
		Random numero = new Random(start);
		return numero.nextInt((end + 1));
	}

	public static void main(String[] args) {
		Registry reg = null;
		int puerto = 5555;
		try {
			System.out.println("Creando registro de objetos...");
			reg = LocateRegistry.createRegistry(puerto);
		} catch (Exception e) {
			System.out.println("ERROR: No se ha podido crear el registro");
			e.printStackTrace();
			System.exit(-1);
		}
		System.out.println("Creando el objeto servidor...");
		ServidorChiste serverObject = new ServidorChiste();
		try {
			System.out.println("Inscribiendo el objeto servidor en el registro");
			String nombreFuncion = "chiste";
			System.out.println("Nombre de función: " + nombreFuncion);
			reg.rebind(nombreFuncion, (RMIChistes) UnicastRemoteObject.exportObject(serverObject, 0));
		} catch (Exception e) {
			System.out.println("ERROR: No se ha podido inscribir el objeto servidor.");
			e.printStackTrace();
			System.exit(-1);
		}
	}

}
