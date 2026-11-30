package Nivel1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ejer4 {
	
	static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

	public static void main(String[] args) {
		

	}
	
	//metodo para pedir una contraseña
	public static String pedirContraseña() throws IOException {
		System.out.print("Contraseña: ");
		String contraseña = entrada.readLine();
		
		return contraseña;
	}
	
	

}
