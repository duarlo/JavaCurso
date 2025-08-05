package peliculas;

public class desiciones {
	public static void main(String[] args) {
		int launchDate = 1999;
		boolean includeIn = true;
		double filmGrade = 8.2;
		String plan = "plus";
		
		if (launchDate > 2022) {
			System.out.println("Peliculas más populares");
		}
		else {
			System.out.println("Peliculas por recordar");
		}
		
		if (includeIn || plan.equals("plus")) {
			System.out.println("disfrute su pelicula");
		}
		else {
			System.out.println("Pelicula no disponible");
		}
	}
}
