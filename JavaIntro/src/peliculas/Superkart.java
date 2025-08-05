package peliculas;

import java.util.Scanner;

public class Superkart {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println(
				
				"""
				
				Bienvenidos a superkart
				
				------------------------
				
				Hoy todas sus comprar superiores a 120.00 tendran un descuento de 10% aproveche
				
				------------------------
 
						""");
		System.out.println("Introduce tu factura final");
		double userBill = scn.nextDouble();
		double result = (userBill >= 120) ? userBill*0.9 : userBill;
		System.out.println(String.format("Usted paga %s",result));
		
	}
}
