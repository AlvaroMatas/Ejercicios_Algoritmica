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
		String contrasenyaGuardada = contrasenya();
		String contrasenyaLogIn = pedirContrasenya();
		boolean acertada = false;
		int intentos = 3;

		while (!acertada) {
			for (int i = 0; i < intentos && !acertada; i++) {
				if (contrasenyaLogIn == contrasenyaGuardada) {
					System.out.println("Contraseña correcta");
					acertada = true;
				}else {
					System.out.println("Contraseña incorrecta, te quedan " + (intentos - i) + " intentos");
				}
			}
		}

	}

}
