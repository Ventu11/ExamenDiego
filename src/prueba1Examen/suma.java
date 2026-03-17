package prueba1Examen;

import java.util.Scanner;

public class suma {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Primer numero: ");
		int num1 = sc.nextInt();
		System.out.print("Segundo numero: ");
		int num2 = sc.nextInt();
		
		int resultado = num1 + num2;
		
		System.out.println("El resultado es: " + resultado);
		sc.close();
	}

}
