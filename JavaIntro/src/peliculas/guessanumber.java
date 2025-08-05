package peliculas;

import java.util.Random;
import java.util.Scanner;

public class guessanumber {
public static void main(String[] args) {
	// instanciar la clase random
	Random rnd = new Random();
	// instanciar la clase Scanner
	Scanner scn =  new Scanner(System.in);
	// asignado el valor aleatorio
	int toGuess = rnd.nextInt(100);
	// Verifica el numero
	//System.out.println(toGuess);
	/*
	 * Es un juego que consiste que el jugador debera adifinar el numero en 5 intentos
	 * solo sele daran pistas si el numero es mayor o menor
	 * se le dara un mensaje si el jugadro ha acertado
	 * o sele dara otro mensaje si ha llegado al limite de intentos*/
	System.out.println(
			"""
			*****************************
			Jueguemos a adivinar un numero
			*****************************
			Tiene(s) 5 intentos
			*****************************
			Solo se te dira un pista si
			estas por encima o por dejabo
			*****************************
			"""
			);

	int userNumber;
	int maxAttempts = 5;
	for (int i = 0 ; i < maxAttempts; i++) {
		int attempt = i + 1;
		System.out.println(String.format("intento %s",attempt));
		userNumber = scn.nextInt();
		if (userNumber > toGuess) 
		{
			System.out.println("El numero es menor");
		};
		if (userNumber < toGuess) 
		{
			System.out.println("El numero es mayor");
		};
		if (userNumber == toGuess) 
		{
			System.out.println(String.format("Has adivinado el numero, felicidades. Lo has logrado en %s intentos",attempt));
			break;
		};
		if ( maxAttempts == attempt )
		{
			System.out.println(String.format("El numero era %s, lo siento has fallado",toGuess));
			break;
		}
	};
	
}
}
