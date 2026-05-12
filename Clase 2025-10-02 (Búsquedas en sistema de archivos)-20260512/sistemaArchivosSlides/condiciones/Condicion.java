package sistemaArchivosSlides.condiciones;

import sistemaArchivosSlides.Archivo;

public abstract class Condicion {
    public abstract boolean cumple(Archivo archivo);
}
