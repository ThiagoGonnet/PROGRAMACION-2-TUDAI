package sistemaArchivosCopia;

import sistemaArchivosCopia.condiciones.Condicion;

import java.util.ArrayList;

public class Directorio extends ElementoSA{
    protected ArrayList<ElementoSA> elementos;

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

    public ArrayList<ElementoSA> buscar(Condicion condicion){
        ArrayList<ElementoSA> resultado = super.buscar(condicion);
        for (ElementoSA elemento : elementos) {
            resultado.addAll(elemento.buscar(condicion));
        }
        return resultado;
    }

    @Override
    protected void imprimirArbol(String prefijo, boolean esUltimo) {
        String conector = esUltimo ? "└── " : "├── ";
        System.out.println(prefijo + conector + this + "/");

        String prefijoHijos = prefijo + (esUltimo ? "    " : "│   ");
        for (int i = 0; i < elementos.size(); i++) {
            ElementoSA hijo = elementos.get(i);
            boolean ultimoHijo = (i == elementos.size() - 1);
            hijo.imprimirArbol(prefijoHijos, ultimoHijo);
        }
    }

    @Override
    public ElementoSA copiar() {
        Directorio copia = this.crearElemento();
        for (ElementoSA elemento : this.elementos) {
            ElementoSA copiaElemento = elemento.copiar();
            copia.addElemento(copiaElemento);
        }
        return copia;
    }
    public Directorio crearElemento(){
        return new Directorio(this.getNombre());
    }

    public boolean tieneElementos(){
        return !this.elementos.isEmpty();
    }

    public ElementoSA copiar(Condicion condicion){
        Directorio copia = this.crearElemento();
        for (ElementoSA elemento : this.elementos) {
            ElementoSA copiaElemento = elemento.copiar(condicion);
            if (copiaElemento !=null){ //acá atajos los nules
                copia.addElemento(copiaElemento);
            }//else no hago nada, no lo agrego
        }
        if (copia.tieneElementos())
            return copia;
        else
            return null; //ojo, quién lo ataja?
    }

}
