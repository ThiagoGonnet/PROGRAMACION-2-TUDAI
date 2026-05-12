package sistemaArchivosCopia;

import sistemaArchivosCopia.condiciones.Condicion;

public class AccesoDirecto extends ElementoSA {

    private static double tamanio = 1.0;
    private ElementoSA loQueApunta; //el destino del AD
    private static final String PREFIJO = "Acceso directo a ";

    public AccesoDirecto(ElementoSA loQueApunta) {
        super(PREFIJO +loQueApunta.getNombre());
        this.loQueApunta = loQueApunta;
    }

    @Override
    public double getTamanio() {
        return tamanio;
    }

    @Override
    public int cantElementos() {
        return 1;
    }

    @Override
    protected void imprimirArbol(String prefijo, boolean esUltimo) {
        String conector = esUltimo ? "└── " : "├── ";
        // Ejemplo: "Documento@ -> DocumentoReal"
        String apuntado = (loQueApunta != null) ? (" -> " + loQueApunta) : "";
        System.out.println(prefijo + conector + this + apuntado);
    }

    public ElementoSA getLoQueApunta() {
        return loQueApunta;
    }

    @Override
    public String toString() {
        return "@"+super.toString();
    }

    @Override
    public ElementoSA copiar() {
        AccesoDirecto copia = new AccesoDirecto(this.getLoQueApunta());
        return copia;
    }

    @Override
    public ElementoSA copiar(Condicion condicion) {
        return null; //Hacerlo!!!
    }
}
