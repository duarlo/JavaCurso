package peliculas;

import java.util.Scanner;

public class iseven {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Es escribe un numero y te dire si es par");
		int userNumber = scn.nextInt();
		// condicion
		String msg = (userNumber % 2 == 0) ? "par":"impar";
		System.out.println(String.format("EL numero %s es un numero %s. :)", userNumber,msg));
		
		
	}
}
 