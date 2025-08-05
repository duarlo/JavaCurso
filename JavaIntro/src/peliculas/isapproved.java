package peliculas;

import java.util.Scanner;

public class isapproved {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		
		System.out.println("""
				*****************************
				
				Introduce el nombre del estudiante
				
				*****************************
				""");
		
		String studendName = scn.nextLine();
		
		System.out.println("""
				*****************************
				
				Introduce la calificación el estudiante
				
				*****************************
				""");
		float studentGrade = scn.nextFloat();
		
		String status = "";
		if(studentGrade>=7) {
			status = "Aprobado";
		};
		if(studentGrade<7&&studentGrade>=5) {
			status = "se va a repechaje";
		};
		if(studentGrade<5) {
			status = "ese compa ya esta muerto no mas no le han avisado XDXDXD";
		};
		
		System.out.println(String.format("""
				********************************************
				El estudiante, %s.
				Tiene de calificación %s
				y %s
				********************************************
				""",studendName,studentGrade,status));

	
	}
}
