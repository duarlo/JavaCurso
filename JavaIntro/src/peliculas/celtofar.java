package peliculas;

import java.util.Scanner;

public class celtofar {
	public static void main(String[] args) {
		String msg1="""
				Bienvenido al sistema converso de unidades escriba 1 para Celsius a Farenheit o 2 para farenheit a celsius
				""";
		Scanner scn = new Scanner(System.in);
		//selector
		System.out.println(msg1);
		int selection = scn.nextInt();
		
		if (selection == 1) {
			String msg2a = """
					Para escriba el dato de temperatura en C
					""";
			System.out.println(msg2a);
			double temp = scn.nextDouble();
			double conv = (temp*9)/5 + 32;
			System.out.println("La temperatura en F es: "+conv);
		}
		else if(selection == 2){
			String msg2b = """
					Para escriba el dato de temperatura en F
					""";
			System.out.println(msg2b);
			double temp = scn.nextDouble();
			double conv = ((temp-32)*5)/9;
			System.out.println("La temperatura en C es: "+conv);
		}
		else {
			System.out.println("Error");
		}
		
	}
}
