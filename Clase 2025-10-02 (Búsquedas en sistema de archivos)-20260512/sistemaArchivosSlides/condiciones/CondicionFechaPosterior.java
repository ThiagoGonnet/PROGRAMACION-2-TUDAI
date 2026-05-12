package sistemaArchivosSlides.condiciones;

import sistemaArchivosTP9.Archivo;

import java.time.LocalDate;

public class CondicionFechaPosterior extends Condicion{
    LocalDate fechaMinima;

    public CondicionFechaPosterior(LocalDate fechaMinima) {
        this.fechaMinima = fechaMinima;
    }

    @Override
    public boolean cumple(Archivo archivo) {
        return archivo.getFechaCreacion().isAfter(fechaMinima);
    }
}
