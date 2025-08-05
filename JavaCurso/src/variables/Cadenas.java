package variables;

public class Cadenas {
public static void main(String[] args) {
	System.out.println("*** Manejo de cadenas ***");
	var cadena1 = "Hola";//cadena de una sola linea

	var cadena2 = new String("Mundo");// instanciado un objeto de tipo String

	var cadena3 = cadena1 + " " + cadena2;//concatenación de cadenas

	// Cadena con multiples lineas de texto(text block)

	var cadena4 = 
	"""
	Este
	es 
	un 
	textomultilinea
	""";
	System.out.println("Ejemplo de cadena 1\n"
			+ cadena1
			+ "\nEjemplo de cadena 2\n"
			+ cadena2
			+ "\nEjemplo de cadena 3(concatenacion de cadenas)\n"
			+ cadena3
			+"\nEjemplo de cadena 4(text block)\n"
			+ cadena4);
	
	

}
}
