package sistemaArchivosSlides.condiciones;

import sistemaArchivosSlides.Archivo;

public class CondicionNOT extends Condicion {
    Condicion cond;

    public CondicionNOT(Condicion cond) {
        this.cond = cond;
    }

    @Override
    public boolean cumple(Archivo archivo) {
        return !cond.cumple(archivo);
    }
}
