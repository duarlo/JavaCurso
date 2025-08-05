package peliculas;

import java.util.Scanner;

public class WorkDays {

public static void main(String[] args) {
	String diasLaborables[] = {"lunes","martes","miercoles","jueves","viernes"}; 
	String diasNoLaborables[] = {"sabado","domingo"};
	Scanner scn = new Scanner(System.in);
	System.out.println("Escriba un dia de la semana");
	String userDay = scn.nextLine(); 
	
	String ans = "Error";
	for (int i = 0;i < diasLaborables.length; i ++) {
		if (diasLaborables[i].equals(userDay)) {
			ans = "día laborable";
		}
	}
	for (int j = 0;j < diasNoLaborables.length; j ++) {
		if (diasNoLaborables[j].equals(userDay)) {
			ans = "dia no laborable";
		}
	}
	if (ans.equals("Error")==false) {
		System.out.println(String.format("""
				El dia %s es %s
				""", userDay,ans));
	}
	else {
		System.out.println(ans);
	}
	scn.close();
	
	
}

}
