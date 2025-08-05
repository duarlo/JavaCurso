package peliculas;

public class nuevaspeliculas {
	public static void main(String[] args) {
		System.out.println("Bienvvenidos a screen match");
		System.out.println("Pelicula matrix");
		
		int launchDate = 1999;
		boolean includeIn = true;
		double filmGrade = 8.2;
		
		double avg = (filmGrade + 6.0 + 9.0)/3 ;
		System.out.println(avg);
		
		String synopsis = 
				"""
				Es una pelicula que donde un chavo descubre que esta en una simulacion
				entonces tratan de destruir a la la matrix
				La pelicula fue estrenada en:
				""" + launchDate
				;
		System.out.println(synopsis);
		
		int clasification = (int) (avg/2);
		
		System.out.println("clasificación: "+clasification);
	}
}
