package Nivel2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ejer2 {
	
	static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

	public static void main(String[] args) throws IOException {
		/* Pide un entero positivo y muestra sus cifras en orden inverso. 
Ejemplo: 1234 → 4321. */
		
		numInverso();

	}
	
	// Metodo para pedir numero
	public static int pedirNum() throws IOException {
		int numero = 0;
		boolean valido = false;

		while (!valido) {
			try {

				System.out.print("Dime tu numero: ");
				numero = Integer.parseInt(entrada.readLine());

				if (numero >= 0) {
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
	
	//Metodo para invertir el numero
	public static void numInverso() throws IOException {
		int numeroUsuario = pedirNum();
		
		int numCopia = numeroUsuario;
		int numInverso = 0;
		
		while (numCopia > 0) {
			int cifra = numCopia % 10;
			numInverso = numInverso * 10 + cifra;
			
			numCopia = numCopia / 10;
		}
		
		System.out.println("El numero " + numeroUsuario + " al reves es: " + numInverso);
	}

}
