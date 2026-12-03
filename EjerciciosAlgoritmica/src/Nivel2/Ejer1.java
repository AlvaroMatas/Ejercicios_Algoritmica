package Nivel2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ejer1 {
	
	static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

	public static void main(String[] args) throws IOException {
		/*  Análisis de cifras Pide un número entero positivo y muestra cuántas cifras tiene, la 
suma de sus cifras y cuál es la mayor. Ejemplo: para 4825, tiene 4 cifras, su suma es 19 
y la mayor es 8. */

		separarNumero();
		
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
	
	//Metodo para separar el numero y decir el mayor, las cifras que tiene y la suma de sus cifras
	public static void separarNumero() throws IOException {
		int numero = pedirNum();
		
		int copia = numero;
		int cifras = 0;
		int sumaCifras = 0;
		int mayor = 0;
		
		while (copia > 0) {
			int cifra = copia % 10;
			cifras++;
			sumaCifras += cifra;
			
			if (mayor < cifra) {
				mayor = cifra;
			}
			
			copia = copia / 10;
		}
		
		System.out.println("El numero tiene " + cifras + " cifras");
		System.out.println("El numero mayor es el " + mayor);
		System.out.println("La suma de sus cifras es " + sumaCifras);
	}
	

}
