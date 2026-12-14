package Nivel2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ejer4 {
	
	static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));
	static int saldo = 1000;

	public static void main(String[] args) throws IOException {
		/* . Cajero automático Parte de un saldo inicial de 1000. Ofrece un menú para 
consultar saldo, ingresar dinero, retirar dinero y salir. Rechaza cantidades no positivas 
y retiradas superiores al saldo. El menú se repite hasta elegir salir. */
		
		System.out.println("*****CAJERO AUTOMATICO*****");
		System.out.println("[1] Consultar saldo \n"
				+ "[2] Ingresar dinero \n"
				+ "[3] Retirar dinero \n"
				+ "[4] SALIR");
		int opcion = pedirOpcion();
		

	}

	//Metodo para pedir opcion del menu
	private static int pedirOpcion() throws IOException {
		int opcion = 0;
		
		System.out.print("Que quieres hacer: ");
		opcion = Integer.parseInt(entrada.readLine());
		boolean valido = false;
		
		while (!valido) {
			try {
				if (opcion >= 1 && opcion <= 4) {
					valido = true;
				}else {
					System.out.println("ERROR: introduce un numero entre 1 y 4");
					System.out.print("Vuelve a introducir tu opción: ");
					opcion = Integer.parseInt(entrada.readLine());
				}
			} catch (NumberFormatException e) {
				System.out.println("ERROR: tienes que introducir un valor numérico");
				System.out.print("Vuelve a introducir tu opción: ");
				opcion = Integer.parseInt(entrada.readLine());
			}
		}
		return 0;
	}

}
