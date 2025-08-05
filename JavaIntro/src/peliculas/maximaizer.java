package peliculas;

import java.util.Scanner;

public class maximaizer {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Introduce un numero");
		double firstNumber = scn.nextDouble();
		System.out.println("Introduce otro numero");
		double secondNumber = scn.nextDouble();
		
		if (firstNumber>secondNumber) {
			System.out.println(String.format("El numero %s es mayor", firstNumber));
		}
		if (firstNumber<secondNumber) {
			System.out.println(String.format("El numero %s es mayor", secondNumber));
		}
		if (firstNumber==secondNumber) {
			System.out.println("Ambos numeros son iguales");
		}
	}
}
