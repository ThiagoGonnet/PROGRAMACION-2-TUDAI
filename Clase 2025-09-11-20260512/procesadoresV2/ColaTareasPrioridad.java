package procesadoresV2;

public class ColaTareasPrioridad extends ColaTareas {

	public boolean esMenor(Tarea t1, Tarea t2) {
		return t1.getPrioridad()<t2.getPrioridad();
	}

}
