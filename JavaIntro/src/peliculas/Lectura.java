package peliculas;

import java.util.Scanner;

public class Lectura {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		System.out.println("Escribe tu pelicula favorita");
		String movie = scn.nextLine();
		System.out.println("Escribe su fecha de lanzamiento");
		int releaseDate = scn.nextInt();
		System.out.println("Escribe la nota de la pelicula");
		float rateMovie = scn.nextFloat();
		
		System.out.println(String.format("""
				Película:%s
				Fecha de lanzamiento:%s
				Nota:%s
				""",movie,releaseDate,rateMovie));
		scn.close();
		
	}
}
