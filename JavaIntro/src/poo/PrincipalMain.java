package poo;

public class PrincipalMain {
	public static void main(String[] args) {
		Peliculas miPelicula = new Peliculas();
		miPelicula.name = "Minecraft";
		miPelicula.releaseDate= 2025;
		miPelicula.movieLength=100;
		
		System.out.println(String.format("Mi peliculas es: %s \nFecha de lanzamiento: %s \nDuranción de la pelicula en minutos: %s", miPelicula.name,miPelicula.releaseDate,miPelicula.movieLength));
		
		Peliculas miPelicula2 = new Peliculas("Matrix",1999,120,true);
		System.out.println(miPelicula2.toString());
		miPelicula2.evaluate(6);
		miPelicula2.evaluate(8);
		miPelicula2.evaluate(10);
		System.out.println(miPelicula2.avgGrade);
		System.out.println(miPelicula2.toString());
	}
}
