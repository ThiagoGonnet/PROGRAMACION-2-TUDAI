package procesadoresV2;

import java.util.ArrayList;

public class ProcesadorPrioridad extends Procesador{

	public boolean esMenor(Tarea t1, Tarea t2) {
		return t1.getPrioridad()<t2.getPrioridad();
	}
	
}
