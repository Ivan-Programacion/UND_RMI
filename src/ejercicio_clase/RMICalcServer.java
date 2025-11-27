package ejercicio_clase;

import java.rmi.RemoteException;

// Definicion del protocolo en SERVER
public class RMICalcServer implements RMICalcInterface {
	public int suma(int a, int b) throws RemoteException {
		return (a + b);
	}

	public int resta(int a, int b) throws RemoteException {
		return (a - b);
	}

	public int multip(int a, int b) throws RemoteException {
		return (a * b);
	}

	public int div(int a, int b) throws RemoteException {
		return (a / b);
	}
}
