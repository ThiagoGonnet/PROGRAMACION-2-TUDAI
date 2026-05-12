package sistemaArchivosCopia.condiciones;

import sistemaArchivosCopia.ElementoSA;

public class CondicionNombreIgual extends Condicion {
    String nombreQueBusco;

    public CondicionNombreIgual(String nombreQueBusco) {
        this.nombreQueBusco = nombreQueBusco;
    }

    @Override
    public boolean cumple(ElementoSA elemento) {
        return elemento.getNombre().equals(nombreQueBusco);
    }
}
