package exercicio1;

import java.util.Scanner;

public class Soma {
	
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		int num1;
		int num2;
		int soma;
		
		System.out.println("Digite o primeiro número da soma: ");
		num1 = scanner.nextInt();
		
		System.out.println("Digite o segundo número da soma: ");
		num2 = scanner.nextInt();
		
		soma = num1 + num2;
		
		System.out.println("A soma é: " + soma);
		
		scanner.close();
	}
}