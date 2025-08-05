package peliculas;

import java.util.Scanner;

public class Donacion {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Bienvenido a al sistema de donación de sangre");
		System.out.println("Introduce la edad del paciente");
		int userAge = scn.nextInt();
		System.out.println("Introduce el peso del paciente");
		double userWeight = scn.nextDouble();
		
		String response = (userAge>=18 && userAge<=65 && userWeight > 65)?"El paciente es candidato a ser donador":"El paciente no es candidato para ser donador";
		System.out.println(response);
	}
}
