package variables;

import java.text.DecimalFormat;
import java.util.Scanner;

public class ReservaHotel {
public static void main(String[] args) {
	/*
	 * Realizar el siguiente reto: Capturar el detalle de la reservación de hoteles.
	 * 
	 * Nombre del cliente
	 * Dias de Estancia
	 * Tarifa Diaria
	 * Indicar si la habitanción tiene vista al mar
	 * 
	 * Aginar valores
	 * */
	String nameClient ;
	int daysStay;
	final double FEE_STAY_DAILY= 450.00d;
	boolean hasSightToSea; 
	
	// Crear objeto scanner
	Scanner  sc = new Scanner(System.in);
	// Crear el objeto Decimalformat
	DecimalFormat df = new DecimalFormat("#.00");
	
	System.out.println("Ingrese el nombre del cliente:");
	nameClient = sc.nextLine();
	System.out.println("Ingrese cuantos dias se quedara el cliente");
	daysStay = sc.nextInt();
	System.out.println("Tiene vista al mar la habitación");
	hasSightToSea =sc.hasNext(); 
	sc.close();
	double summaryClient = FEE_STAY_DAILY *(double)daysStay;
	
	System.out.println("Nombre del cleinte: "+ nameClient + "\nSe quedada por: "+daysStay+"\nTiene vista al mar: "+hasSightToSea+"\nSe le cobrara al cliente en total: "+df.format(summaryClient));
	
}
}
