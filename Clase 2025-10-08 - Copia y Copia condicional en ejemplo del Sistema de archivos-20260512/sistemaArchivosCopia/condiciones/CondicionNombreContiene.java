package sistemaArchivosCopia.condiciones;

import sistemaArchivosCopia.ElementoSA;

public class CondicionNombreContiene extends Condicion {
    private String substringQueBusco;

    public CondicionNombreContiene(String substringQueBusco) {
        this.substringQueBusco = substringQueBusco;
    }

    @Override
    public boolean cumple(ElementoSA archivo) {
        return archivo.getNombre().contains(substringQueBusco);
    }
}
