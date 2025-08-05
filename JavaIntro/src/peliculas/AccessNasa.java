package peliculas;

import java.util.Scanner;

public class AccessNasa {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		String superSecretPassword = "123456";
		String msg = """
				Bienvenido a la NASA
				--------------------
				
				Introduzca su clave de acceso
				""";
		System.out.println(msg);
		String userPassword = scn.nextLine();
		String msg2 = """
				---------------------
				ahora introduzca su nivel de acceso
				""";
		System.out.println(msg2);
		int userLevelAccess = scn.nextInt(); 
		if (userPassword.equals(superSecretPassword) == true && userLevelAccess>=1 && userLevelAccess<=3) {
			System.out.println("Acceso Autorizado");
		}
		else {
			System.out.println("Acceso Denegado");
		}
		
	}
}
