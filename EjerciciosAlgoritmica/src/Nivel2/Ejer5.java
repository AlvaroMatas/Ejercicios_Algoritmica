package Nivel2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ejer5 {
	
	static BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

	public static void main(String[] args) throws IOException {
		/* . Registro de notas Pide notas entre 0 y 10 hasta que se introduzca -1. Ignora las 
notas fuera de ese rango y muestra un aviso. Al terminar, muestra la media, la nota más 
alta y cuántas personas han aprobado —nota igual o superior a 5—. Gestiona el caso 
de que no se haya introducido ninguna nota válida.
 */
		pedirNotas();

	}
	
	//metodo para pedir las notas
	public static void pedirNotas() throws IOException {
		
		double nota = 0;
		double media = 0;
		int personasAprobadas = 0;
		int totalNotas = 0;
		double sumaNotas = 0;
		double notaMasAlta = 0;
		
		do {
			try {
				System.out.println("*****Registro de notas*****");
				System.out.println("***Introduce -1 para ver la media, nota más alta y cuantos han aprobado***");
				System.out.print("Nota: ");
				nota = Integer.parseInt(entrada.readLine().replace( ',', '.'));
				
				
				if (nota >= 0 && nota <= 10) {
					
					totalNotas++;
					sumaNotas += nota;
					
					media = sumaNotas/totalNotas;
					
					if (nota >= 5) {
						personasAprobadas++;
					}
					
					if (nota > notaMasAlta) {
						notaMasAlta = nota;
					}
					
				}else if(nota != -1){
					System.out.println("ERROR: la nota tiene que ser entre 0 y 10");
					
				}
				
				System.out.println();
				System.out.printf("Media de las notas: %.2f", media);
				System.out.println();
				System.out.println("Total de personas aprobadas: " + personasAprobadas);
				System.out.println("Nota mas alta: " + notaMasAlta);
				
			} catch (NumberFormatException e) {
				System.out.println("ERROR: debes introducir un valor numérico");
			}
		} while (nota != -1);
		
		
	}

}
