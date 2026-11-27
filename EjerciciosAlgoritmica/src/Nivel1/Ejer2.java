package Nivel1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ejer2 {

	/*
	 * Tabla de multiplicar Pide un número y muestra su tabla de multiplicar del 1
	 * al 10. Como ampliación, permite elegir el límite de la tabla.
	 */
	static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

	public static void main(String[] args) throws IOException {

		tablaMultiplicar();
	}

	// Metodo para mostrar el bucle de 1 hasta el numero que ponga
	private static void tablaMultiplicar() throws IOException {

		System.out.print("Numero en el que quieres parar de multiplicar: ");
		int finMultiplicar = pedirNum();
		System.out.print("Numero que quieres multiplicar: ");
		int numeroAMultiplicar = pedirNum();

		for (int i = 0; i <= finMultiplicar; i++) {
			System.out.println(numeroAMultiplicar + " x " + i + " = " + numeroAMultiplicar * i); //Hacemos la operacion
		}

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
