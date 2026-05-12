package sistemaArchivosCopia;

import sistemaArchivosCopia.condiciones.Condicion;

import java.time.LocalDate;
import java.util.ArrayList;

public abstract class ElementoSA {

    private String nombre;  //get y set
    private LocalDate fechaCreacion;

    public ElementoSA(String nombre) {
        this.nombre = nombre;
        this.fechaCreacion = LocalDate.now();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDate fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public abstract double getTamanio();
    public abstract int cantElementos();

    public ArrayList<ElementoSA> buscar(Condicion condicion){
        ArrayList<ElementoSA> resultado = new ArrayList<>();
        if (condicion.cumple(this))
            resultado.add(this);
        return resultado;
    }
    @Override
    public boolean equals(Object o) {
        try{
            ElementoSA otroElemento =  (ElementoSA)o;
            return otroElemento.getNombre().equals(this.getNombre());
        } catch (ClassCastException e){
            return false;
        }
    }

    public final void imprimirArbol() {
        imprimirArbol("", true);
    }

    // Hook polimórfico: cada subtipo define cómo se imprime
    protected abstract void imprimirArbol(String prefijo, boolean esUltimo);

    @Override
    public String toString() {
        return getNombre();
    }

    public abstract ElementoSA copiar();
    public abstract ElementoSA copiar(Condicion condicion);

}
