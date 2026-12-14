package Nivel2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ejer4 {

	static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));
	static int saldo = 1000;

	public static void main(String[] args) throws IOException {
		/*
		 * . Cajero automático Parte de un saldo inicial de 1000. Ofrece un menú para
		 * consultar saldo, ingresar dinero, retirar dinero y salir. Rechaza cantidades
		 * no positivas y retiradas superiores al saldo. El menú se repite hasta elegir
		 * salir.
		 */

		System.out.println("*****CAJERO AUTOMATICO*****");
		int opcion;

		do {
			System.out.println("[1] Consultar saldo \n" + "[2] Ingresar dinero \n" + "[3] Retirar dinero \n" + "[4] SALIR");
			opcion = pedirOpcion();
			
			switch (opcion) {
			case 1:
				consultarSaldo();
				break;
			case 2:
				ingresarDinero();
				break;
			case 3:
				retirarDinero();
				break;

			default:
				System.out.println("*****SALIENDO DEL PROGRAMA*****");
				break;
			}
		} while (opcion != 4);

	}

	// Metodo para pedir opcion del menu
	private static int pedirOpcion() throws IOException {
		int opcion = 0;

		System.out.print("Que quieres hacer: ");
		opcion = Integer.parseInt(entrada.readLine());
		boolean valido = false;

		while (!valido) {
			try {
				if (opcion >= 1 && opcion <= 4) {
					valido = true;
				} else {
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
		return opcion;
	}
	
	//Metodo para consultar saldo
	private static void consultarSaldo() {
		System.out.println();
		System.out.println("*****Vas a consultar cuanto saldo tienes*****");
		System.out.println("Saldo: " + saldo + "€");
		System.out.println();
		
	}

	//Metodo para ingresar dinero
	private static void ingresarDinero() throws IOException {
		System.out.println();
		System.out.println("*****Vas a ingresar dinero*****");
		System.out.print("Cantidad a ingresar: ");
		int ingreso = Integer.parseInt(entrada.readLine());
		boolean valido = false;
		
		while (!valido) {
			try {
				if (ingreso >= 0) {
					valido = true;
				}else {
					System.out.println("ERROR: no puedes ingresar numeros negativos");
					System.out.print("Vuelve a introducir tu ingreso: ");
					ingreso = Integer.parseInt(entrada.readLine());
				}
			} catch (NumberFormatException e) {
				System.out.println("ERROR: tienes que introducir un valor numérico");
				System.out.print("Vuelve a introducir tu ingreso: ");
				ingreso = Integer.parseInt(entrada.readLine());
			}
		}
		
		saldo += ingreso;
		
		System.out.println(ingreso + "€ ingresados correctamente");
		System.out.println();
		
	}

	//Metodo para retirar dinero
	private static void retirarDinero() throws IOException{
		System.out.println();
		System.out.println("*****Vas a retirar dinero*****");
		System.out.print("Cantidad a retirar: ");
		int retiro = Integer.parseInt(entrada.readLine());
		boolean valido = false;
		
		while (!valido) {
			try {
				if (retiro <= saldo) {
					valido = true;
				}else {
					System.out.println("ERROR: no puedes retirar mas dinero del que tienes, tienes [" + saldo + "€]");
					System.out.print("Vuelve a introducir la cantidad a retirar: ");
					retiro = Integer.parseInt(entrada.readLine());
				}
			} catch (NumberFormatException e) {
				System.out.println("ERROR: tienes que introducir un valor numérico");
				System.out.print("Vuelve a introducir la cantidad a retirar: ");
				retiro = Integer.parseInt(entrada.readLine());
			}
		}
		
		saldo -= retiro;
		
		System.out.println(retiro + "€ retirados correctamente");
		System.out.println();
		
	}

}
