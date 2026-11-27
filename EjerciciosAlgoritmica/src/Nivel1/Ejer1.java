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
		
		int valorNumerico = pedirNum();
		
		System.out.println("Numeros del 1 al " + valorNumerico + ": \n" + bucleNumeros());

	}
	
	//Metodo para mostrar el bucle de 1 hasta el numero que ponga
	private static String bucleNumeros() {
		
		
		
		return null;
	}

	//Metodo para pedir numero
	public static int pedirNum() throws IOException{
		int numero = 0;
		
		System.out.print("Dime un numero: ");
		numero = Integer.parseInt(entrada.readLine());
		
		return numero;
	}
	
	//Metodo para comprobar si el numero es valido
	public static boolean comprobarNum(int n) {
		
		boolean valido = false;
		
		while (!valido) {
			try {
				if (n > 0) {
					valido = true;
				}else {
					System.out.println("ERROR: no se pueden introducir valores numeros");
				}
			} catch (NumberFormatException e) {
				System.out.println("ERROR: introduce un valor numerico");
			}
		}
		
		return valido;
	}

}
