package Nivel2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ejer3 {
	
	static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

	public static void main(String[] args) {
		/* Pide números hasta que se introduzca 0 y muestra el 
segundo valor más alto distinto del mayor. Ejemplo: 8, 3, 8, 5, 0 → segundo mayor: 
5. Si no existe, indícalo. */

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
	
	

}
