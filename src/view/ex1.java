//1. Crie uma função recursiva que exiba a quantidade de dígitos de um número inteiro passado como parâmetro: 
//O código deve trazer como comentários: 
//A condição de parada Como escrever a função para o termo n em função do termo anterior 

package view;

import java.util.Scanner;

public class ex1 {

    public static void main(String[] args) {
	Scanner entrada = new Scanner(System.in);

        System.out.print("Digite um número inteiro:");
	int numero = entrada.nextInt();
        
        System.out.println("O número " + numero + " tem " + contar(numero) + " dígito(s).");

	entrada.close();
    }

    public static int contar(int n) {
        // CONDIÇÃO DE PARADA: se o número for menor que 10, ele possui apenas um dígito.
        // Retornamos 1 para encerrar a recursividade.
        if (n < 10) {
            return 1;
        }

        // FUNÇÃO PARA O TERMO N EM FUNÇÃO DO TERMO ANTERIOR:
        // soma-se 1 (referente ao dígito que está sendo "removido") ao 
        // resultado da chamada recursiva com o número dividido por 10.
        else {
            return 1 + contar(n / 10);
        }
    }
}