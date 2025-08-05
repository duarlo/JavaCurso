package peliculas;

import java.util.Scanner;

public class ultrasecret {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		String ultraSecretPassword = "123456";
		System.out.println(
				"""
				*******************************
				
				Bienvenido a la MASA 
				
				*******************************
				
				""");
		while(true) {
			System.out.println("Introduce la contraseña");
			String userMsg = scn.nextLine();
			if (userMsg.equals(ultraSecretPassword)){
				System.out.println("Acceso Permitido, bienvenido");
				break;
			}
			else {
				System.out.println("Constraseña incorrecta");
			}
		}
	}
}
