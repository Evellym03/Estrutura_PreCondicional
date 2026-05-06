package estruturaPreCondicional;

import java.util.Scanner;

public class Exercicio03 {

	public static void main(String[] args) {
		int i = 0;
        String nome;
        Scanner ler = new Scanner(System.in);
        System.out.println("Nome do usuário: ");
        nome = ler.nextLine();

        while(i <= 10) {
            System.out.println(nome);
        i++;

        ler.close();
        
        }
        
	}
	
}