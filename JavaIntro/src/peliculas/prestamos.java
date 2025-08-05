package peliculas;

import java.util.Scanner;

public class prestamos {
public static void main(String[] args) {
	Scanner scn = new Scanner(System.in);
	String welcomeMsg = 
			"""
			Bievenido a BancoGidotas
			
			------------------------
			
			Solicite un prestamo con la tasa de interes más culera que legalmente
			le podemos asignar sin que nos tachen de usura.
			
			puede pedir desde 1000 a 5000 USD
			
			Escriba la cantidad necesaria que usted necesite(solo valores enteros)
			
			--------------------------
			""";
	
	System.out.println(welcomeMsg);
	int userLend = scn.nextInt();
	String skynetReply = (userLend >= 1000 && userLend <= 5000)?String.format("El prestamo de %s ha sido autorizado. Suerte",userLend):String.format("El prestamo de %s ha sido rechazado. Premio o castigo",userLend);
	System.out.println(skynetReply);
}
}
