package sistemaArchivosSlides.condiciones;

import sistemaArchivosSlides.Archivo;

public class CondicionOR extends Condicion {
    Condicion cond1, cond2;

    public CondicionOR(Condicion cond1, Condicion cond2) {
        this.cond1 = cond1;
        this.cond2 = cond2;
    }

    @Override
    public boolean cumple(Archivo archivo) {
        return cond1.cumple(archivo) || cond2.cumple(archivo);
    }
}
