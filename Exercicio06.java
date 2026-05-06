package estruturaPreCondicional;

import java.util.Scanner;

public class Exercicio06 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.print("Digite seu nome: ");
		String nome = ler.nextLine();

		System.out.print("Digite um número N: ");
		int n = ler.nextInt();

		int contador = 1;

		do {
		System.out.println(nome);
		contador++;
		} while (contador <= n);

		ler.close();


	}

}
