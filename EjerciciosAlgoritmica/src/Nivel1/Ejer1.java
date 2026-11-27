package Nivel1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ejer1 {
	
	/* . Contar hasta un número Pide un número positivo y muestra todos los 
números desde 1 hasta ese número. Si se introduce un valor no válido, vuelve a 
pedirlo. */
	
	static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

	public static void main(String[] args) throws IOException{
		
		bucleNumeros();

	}
	
	//Metodo para mostrar el bucle de 1 hasta el numero que ponga
	private static void bucleNumeros() throws IOException {
		
		int finBucle = pedirNum();
		
		for (int i = 1; i < finBucle + 1; i++) {
			System.out.println("Numero " + i);
		}
		
	}

	//Metodo para pedir numero
	public static int pedirNum() throws IOException{
		int numero = 0;
		boolean valido = false;
		
		while (!valido) {
			try {
				
				System.out.print("Dime un numero: ");
				numero = Integer.parseInt(entrada.readLine());
				
				if (numero > 0) {
					valido = true;
				}else {
					System.out.println("ERROR: no se pueden introducir valores negativos");
				}
			} catch (NumberFormatException e) {
				System.out.println("ERROR: introduce un valor numerico");
			}
		}
		
		return numero;
	}
	

}
