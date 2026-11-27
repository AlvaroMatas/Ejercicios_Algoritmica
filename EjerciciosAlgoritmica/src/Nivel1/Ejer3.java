package Nivel1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ejer3 {
	
	/* Adivina el número El programa elige un número secreto (puede ser una 
constante al principio). El usuario intenta adivinarlo y recibe pistas de “mayor” o 
“menor”. Al acertar, muestra el número de intentos */
	
	static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

	public static void main(String[] args) {
		

	}
	
	//Metodo para generar numero aleatorio
	public static int numeroSecreto() {
		int numero = (int) Math.random() * 101;
		
		return numero;
	}
	
	// Metodo para pedir numero
	public static int pedirNum() throws IOException {
		int numero = 0;
		boolean valido = false;

		while (!valido) {
			try {

				System.out.print("Dime un numero: ");
				numero = Integer.parseInt(entrada.readLine());

				if (numero > 0) {
					valido = true;
				} else {
					System.out.println("ERROR: no se pueden introducir valores negativos");
				}
			} catch (NumberFormatException e) {
				System.out.println("ERROR: introduce un valor numerico");
			}
		}

		return numero;
	}

}
