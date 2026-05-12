package sistemaArchivosSlides;

import sistemaArchivosSlides.condiciones.Condicion;

import java.util.ArrayList;

public class Directorio extends ElementoSA{
    private ArrayList<ElementoSA> elementos;

    public Directorio(String nombre) {
        super(nombre);
        this.elementos = new ArrayList<>();
    }

    @Override
    public double getTamanio() {
        double tamanio = 0;
        for (ElementoSA elemento : elementos) {
            tamanio += elemento.getTamanio();
        }
        return tamanio;
    }

    public void addElemento(ElementoSA elemento){
        if(!elementos.contains(elemento)) {
            this.elementos.add(elemento);
        }
    }

    public int cantElementos(){
        int cant = 0;

        for  (ElementoSA elemento : elementos) {
            cant += elemento.cantElementos();
        }

        return  1 + cant;
    }

    public ArrayList<Archivo> buscar(Condicion condicion){
        ArrayList<Archivo> resultado = new ArrayList<>();

        for (ElementoSA elemento : elementos) {
            ArrayList<Archivo> resuladoParcial = elemento.buscar(condicion);
            for (Archivo archivoQueCumple : resuladoParcial) {
                resultado.add(archivoQueCumple);
            }
        }
        return resultado;
    }
}
