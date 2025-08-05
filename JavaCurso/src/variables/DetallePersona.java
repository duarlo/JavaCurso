package variables;

import java.util.Scanner;

public class DetallePersona {
	public static void main(String[] args) {
		String userName;
		int ageUser;
		float heightUser;
		String birthCountry;
		char maritalStatus;

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Ingrese su nombre completo");
		userName = sc.nextLine();
		System.out.println("Ingrese su edad");
		ageUser = sc.nextInt();
		System.out.println("Ingrese su altura");
		heightUser=sc.nextFloat();
		System.out.println("ingrese su pais de origen");
		birthCountry = sc.nextLine();
		System.out.println("Ingrese su estado civil: C para casado y S para soltero");
		maritalStatus = sc.next().charAt(0);
		
		sc.close();
		
		System.out.println("Su nombre es: "+userName+"\nSu edad es: "+ageUser+"\nSu altura es: "+heightUser+"\nSu altura es: "+birthCountry+"\nIngrese su estado civil: "+maritalStatus);

	}
}
