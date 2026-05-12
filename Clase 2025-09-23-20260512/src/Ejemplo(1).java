import java.util.ArrayList;

public class Ejemplo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       
		Farmacia fm = new Farmacia();
		///
		///
		///
	    ArrayList<Medicamento> bayers = fm.buscarTodosLaboratorio("Bayer");
	    ArrayList<Medicamento> raffos = fm.buscarTodosLaboratorio("Raffo");
	    ArrayList<Medicamento> inas = fm.buscarTodosNombre("ina");
	    //(gelatina cafiaspirina) minatura
	    ArrayList<Medicamento> milquis = fm.buscarTodosPrecioMenot(1500);
		   
	}

}
