package Pract;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		//
			Scanner sc = new Scanner(System.in);
			double numero;
			boolean bandera = false;
			int contadorDigitos = 0;
			String numCadena = "";
			char letra = '0';
			while(!bandera) {
				try {
					
					System.out.print("Introduce un numero entre 0 y 99,999: ");
					numero = Math.abs(sc.nextDouble());
					if(numero > 99_999) {
						System.out.println("");
						System.out.println("Tu numero esta fuera del rango");
						System.out.println("");
						
					}else {
						
						if(numero - ((int)(numero)) == 0) {
							numCadena = String.valueOf((int)numero);
							
						}else {
							
							numCadena = String.valueOf(numero);
						}
						
							System.out.println(numCadena);
						for(int i = 0; i < numCadena.length(); i++) {
							letra = numCadena.charAt(i);
							if(!String.valueOf(letra).equals(".")) {
								contadorDigitos++;
							}
						}
						System.out.println("Tu numero tiene: " + contadorDigitos + " cifras.");
						bandera = true;
					}
					
				}catch(Exception ex) {
					
					System.out.println("");
					System.out.println("Error: " + ex.getMessage());
					System.out.println("");
					sc.nextLine();
					
				}
			}
			sc.close();
		//
	}
}
