package Nivel2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ejer3 {
	
	static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

	public static void main(String[] args) throws IOException{
		/* Pide números hasta que se introduzca 0 y muestra el 
segundo valor más alto distinto del mayor. Ejemplo: 8, 3, 8, 5, 0 → segundo mayor: 
5. Si no existe, indícalo. */
		
		saberSegundoMayor();

	}
	
	// Metodo para pedir numero
	public static int pedirNum() throws IOException {
		int numero = 0;
		boolean valido = false;

		while (!valido) {
			try {

				System.out.print("Introduce un numero (0 para terminar): ");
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
	
	//Metodo para saber el segundo mayor
	public static void saberSegundoMayor() throws IOException{
		
		int num;
		int mayor = Integer.MIN_VALUE;
		int segundoMayor = Integer.MIN_VALUE;
		
		do {	
			num = pedirNum();
			
			if (num > mayor) {
				segundoMayor = mayor;
				mayor = num;
			}else if (num > segundoMayor && num != mayor) {
				segundoMayor = num; 
			}
		} while (num != 0);
		
		if (num != Integer.MIN_VALUE) {
			System.out.println("El segundo mayor es el " + segundoMayor);
		}else {
			System.out.println("No existe segundo mayor");
		}
	}
	
	

}
