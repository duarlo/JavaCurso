package peliculas;

import java.util.Scanner;

public class PinkTriangule {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		
		System.out.println("Es posible hacer un triangulo con esos lados descubrelo");
		
		System.out.println("Introduce el primer lado");
		double firstSide = scn.nextDouble();
		System.out.println("Introduce el segundo lado");
		double secondSide = scn.nextDouble();
		System.out.println("Introduce el tercero lado");
		double thirdSide = scn.nextDouble();
		double maxNumber = Math.max(firstSide,Math.max(secondSide, thirdSide));
		String skynetReply = "";
		if(maxNumber==firstSide) {
			skynetReply = (secondSide+thirdSide>firstSide)?"Es posible":"No es posible";
		};
		if(maxNumber==secondSide) {
			skynetReply = (firstSide+thirdSide>secondSide)?"Es posible":"No es posible";
		};
		if(maxNumber==thirdSide) {
			skynetReply = (firstSide+secondSide>thirdSide)?"Es posible":"No es posible";
		};
		System.out.println(skynetReply);
		scn.close();
	}
}
