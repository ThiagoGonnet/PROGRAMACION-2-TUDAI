package sistemaArchivosSlides.condiciones;

import sistemaArchivosSlides.Archivo;

public class CondicionNombreContiene extends Condicion {
    private String substringQueBusco;

    public CondicionNombreContiene(String substringQueBusco) {
        this.substringQueBusco = substringQueBusco;
    }

    @Override
    public boolean cumple(Archivo archivo) {
        return archivo.getNombre().contains(substringQueBusco);
    }
}
