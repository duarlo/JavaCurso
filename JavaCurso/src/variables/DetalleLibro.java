package variables;
import java.text.DecimalFormat;

public class DetalleLibro {
	public static void main(String[] args) {
		// instanciar objeto 
		DecimalFormat df = new DecimalFormat("#.00");
		// Detalle de un libro
		String tituloLibro = "El señor de los anillos";
		int anioPublicacion = 1954;
		boolean libroDisponible = true;
		double precio = 500.50;
		
		System.out.println(tituloLibro+" fue publicado en "+anioPublicacion+". El libro se encuetra disponible: "+libroDisponible+". A un precio de: "+df.format(precio));
		
	}
}
