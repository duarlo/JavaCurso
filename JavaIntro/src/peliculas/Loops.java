package peliculas;

import java.util.Scanner;

public class Loops {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		double nota = 0;
		double acm = 0;
		int totalNotes = 3;
		
		for (int i = 0;i < totalNotes; i++) {
			System.out.println("Escribe la noa que le darias a la pelicula de matrix");
			nota = scn.nextDouble();
			acm = acm + nota;
		}
		
		double avgNote = acm/totalNotes;
		System.out.println(String.format("La nota es: %s",avgNote));
	}

}
