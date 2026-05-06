package estruturaPreCondicional;

import java.util.Scanner;

public class Exercicio05 {

	public static void main(String[] args) {
		int contador = 1;
		int soma = 0;
		
		Scanner ler = new Scanner(System.in);

		while (contador <= 10) {
		System.out.print("Digite o número " + contador + ": ");
		int numero = ler.nextInt();

		soma += numero;
		contador++;
		}

		System.out.println("A soma dos números é: " + soma);

		ler.close();
		
	}
	
}