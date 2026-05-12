package sistemaArchivosCopia;

import sistemaArchivosCopia.condiciones.Condicion;

public class Archivo extends ElementoSA{
    private double tamanio;

    public Archivo(String nombre, double tamanio) {
        super(nombre);
        this.tamanio = tamanio;
    }

    @Override
    public double getTamanio() {
        return tamanio;
    }

    @Override
    public int cantElementos() {
        return 1;
    }

    public void setTamanio(double tamanio) {
        this.tamanio = tamanio;
    }

    @Override
    protected void imprimirArbol(String prefijo, boolean esUltimo) {
        String conector = esUltimo ? "└── " : "├── ";
        System.out.println(prefijo + conector + this);
    }

    @Override
    public ElementoSA copiar() {
        Archivo copia = new Archivo(this.getNombre(), this.getTamanio());
        return copia;
    }

    public ElementoSA copiar(Condicion condicion){
        if (condicion.cumple(this)) {
            return this.copiar();
        }
        else return null; //acordarse de atajar esto!

    }


}
