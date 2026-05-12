package sistemaArchivosSlides;

import sistemaArchivosSlides.condiciones.Condicion;

import java.util.ArrayList;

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

    @Override
    public ArrayList<Archivo> buscar(Condicion condicion) {
        ArrayList<Archivo> resultado = new ArrayList<>();
        if (condicion.cumple(this))
            resultado.add(this);
        return resultado;
    }

    public void setTamanio(double tamanio) {
        this.tamanio = tamanio;
    }


}
