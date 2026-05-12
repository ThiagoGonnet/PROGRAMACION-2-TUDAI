package procesadores;

public class ProcesadorPorPrioridad extends ProcesadorPorOrden {

    public ProcesadorPorPrioridad(String nombre) {
        super(nombre);
    }

    public boolean esMenor(Tarea t1, Tarea t2) {
        return t1.getPrioridad() < t2.getPrioridad();
    }

}
