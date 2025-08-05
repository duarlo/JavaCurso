package variables;

import java.text.DecimalFormat;
import java.util.Scanner;

public class NombreVariables {
	public static void main(String[] args) {
		// Tienda en Línea (Detalle Producto).
		/*
		 * Crear varias variables para almacenar el detalle de un producto
		 * almancenar los siguientes datos
		 * 
		 * Nombre del Producto
		 * Precio
		 * Cantidad Disponible
		 * Indicar si está disponible para venta
		 * 
		 * Asignar valores de pruebaa cada variable, escoger el nombre de cada variable aplicando buenas practicas y mandar a imprimir el valorde cada variable
		 * 
		 * 
		 * */
		// crear Scanner 
		Scanner sc = new Scanner(System.in);
		
		// Importar  decimal format
		DecimalFormat  df = new DecimalFormat("#.00");
		
		String itemName ;
		double priceItem;
		int stockAvalible;
		boolean isAvalible;
		
		System.out.println("Ingrese el nombre del producto");
		itemName = sc.nextLine();
		System.out.println("Ingrese el precio del producto");
		priceItem = sc.nextDouble();
		System.out.println("Cuantas piezas tienes disponible");
		stockAvalible = sc.nextInt();
		sc.close();
		if (stockAvalible> 0) {
			isAvalible = true;
		}
		else {
			isAvalible = false;	
		}
		
		System.out.println("Nombre del producto: "+itemName+"\nPrecio: "+df.format(priceItem)+"\nPiezas disponibles: "+stockAvalible+"\nEsta disponible:"+isAvalible);
		
	}
}
