package Nivel2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ejer1 {
	
	static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

	public static void main(String[] args) {
		/*  Análisis de cifras Pide un número entero positivo y muestra cuántas cifras tiene, la 
suma de sus cifras y cuál es la mayor. Ejemplo: para 4825, tiene 4 cifras, su suma es 19 
y la mayor es 8. */

		
	}
	
	// Metodo para pedir numero
	public static int pedirNum() throws IOException {
		int numero = 0;
		boolean valido = false;

		while (!valido) {
			try {

				System.out.print("Dime el numero que piensas que es: ");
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

}
