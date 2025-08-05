package poo;

public class Peliculas {
	String name;
	int releaseDate;
	int movieLength;
	boolean includeIn;
	double avgGrade;
	int totalUsers;
	
	public Peliculas() {
		avgGrade=0;
	}
	
	public Peliculas(Peliculas pelis) {
		this.name = pelis.name;
		this.releaseDate=pelis.releaseDate;
		this.movieLength= pelis.movieLength;
		this.includeIn= pelis.includeIn;
		this.avgGrade=pelis.avgGrade;
		
	}
	
	public Peliculas(String name,int releaseDate,int movieLength,boolean includeIn)
	{
		this.name=name;
		this.releaseDate=releaseDate;
		this.movieLength= movieLength;
		this.includeIn=includeIn;
		
	}
	
	public Peliculas(String name,int releaseDate,int movieLength,boolean includeIn, double avgGrade)
	{
		this.name=name;
		this.releaseDate=releaseDate;
		this.movieLength= movieLength;
		this.includeIn=includeIn;
		this.avgGrade=avgGrade;
	}
	
	void evaluate(double note)
	{
		avgGrade += note;
		totalUsers++;
	}
	
	double avg() 
	{
		return avgGrade/totalUsers;
	}
	@Override
	public String toString() {
		return String.format("Mi peliculas es: %s \nFecha de lanzamiento: %s \nDuranción de la pelicula en minutos: %s \nSu calificación promedio es: %s",name,releaseDate,movieLength,avg());
	}
	
	
}
