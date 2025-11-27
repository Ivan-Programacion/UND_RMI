package ejercicio_clase_2;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface RMIChistes extends Remote {
	
	public String chiste() throws RemoteException;
	
	public int numRandom(int start, int end) throws RemoteException;
}
