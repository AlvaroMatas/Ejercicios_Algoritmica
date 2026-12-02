package Nivel1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ejer4 {

	static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

	public static void main(String[] args) throws IOException {
		iniciarSesion();
	}

	// metodo para pedir una contraseña
	public static String pedirContrasenya() throws IOException {
		System.out.print("Contraseña: ");
		String contrasenya = entrada.readLine();

		return contrasenya;
	}

	// Metodo para guardar la contraseña
	public static String contrasenya() throws IOException {
		String contrasenya = pedirContrasenya();

		return contrasenya;
	}

	// Metodo para iniciar sesion y comprobar la contraseña
	public static void iniciarSesion() throws IOException {
		System.out.println("Introduce tu nueva contraseña: ");
		String contrasenyaGuardada = contrasenya();
		
		System.out.println("Ingrese la contraseña para entrar (Tienes 3 intentos): ");
		String contrasenyaLogIn = pedirContrasenya();
		boolean acertada = false;
		int intentos = 3;

		while (!acertada && intentos != 1) {
			if (contrasenyaLogIn.equals(contrasenyaGuardada)) {
				System.out.println("Contraseña correcta");
				acertada = true;
			}else {
				for (int i = 0; i < intentos; i++) {
					intentos -= 1;
					System.out.println("Contraseña incorrecta, te quedan " + (intentos) + " intentos");
					contrasenyaLogIn = pedirContrasenya();
				}
				
				if (intentos == 1) {
					System.out.println("Te has quedado sin intentos");
				}
			}
		}

	}

}
