package procesadoresDinamicos;

public class ColaDeTareasPorCPU extends ColaDeTareasPorOrden {

    public boolean esMenor(Tarea t1, Tarea t2) {
        return t1.getUsoCPU() < t2.getUsoCPU();
    }
}
