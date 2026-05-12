package procesadoresV2;

public class ColaTareasCpu extends ColaTareas {

	public boolean esMenor(Tarea t1, Tarea t2) {
		return t1.getUsoCpu()<t2.getUsoCpu();
	}

}
