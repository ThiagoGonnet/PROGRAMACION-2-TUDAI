package sistemaArchivosSlides.condiciones;

import sistemaArchivosSlides.Archivo;

public class CondicionNombreIgual extends Condicion {
    String nombreQueBusco;

    public CondicionNombreIgual(String nombreQueBusco) {
        this.nombreQueBusco = nombreQueBusco;
    }

    @Override
    public boolean cumple(Archivo archivo) {
        return archivo.getNombre().equals(nombreQueBusco);
    }
}
