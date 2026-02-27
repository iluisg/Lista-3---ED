//2. Criar uma aplicação em Java que tenha uma função recursiva que, recebendo um número inteiro de 10 a 999999 e recebendo um 2º número inteiro (de 0 a 9), tenha uma função recursiva que apresente quantas vezes o 2º número aparece no primeiro.  
//• Exemplo1: 1º. Número = 523578; 2º. Número = 5; retorno aparece 2 vezes 
//• Exemplo2: 1º. Número = 836363; 2º. Número = 3; retorno aparece 3 vezes 
//• A validação da entrada e do dígito deve ser feito na main da aplicação e não na função recursiva; 
//• O Código deve apresentar, em formato de comentário, como foi definida a condição de parada; 
//• O Código deve apresentar, em formato de comentário, como foi definida a relação de chamada dos passos; 

package view;

import java.util.Scanner;

public class ex2{
    public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
	        
		System.out.print("Digite um número entre 10 e 999999: ");
	    int numero = entrada.nextInt();
	
	    System.out.print("Digite o dígito a ser contado (0 a 9):");
	    int digito = entrada.nextInt();
	
	    if (numero >= 10 && numero <= 999999 && digito >= 0 && digito <= 9) {
	    	int resultado = verificarOcorrencias(numero, digito);
	        System.out.println("O dígito " + digito + " aparece " + resultado + " vezes em " + numero);
	        } 
	    else{
	            System.out.println("Entrada inválida!");
	        }
	
		 entrada.close();
    }

    public static int verificarOcorrencias(int n, int d) {
        // CONDIÇÃO DE PARADA:
        // Quando o número chega a 0, significa que todos os dígitos foram verificados.
        // retorna-se 0 para encerrar a contagem.
        if (n == 0) {
            return 0;
        }

        // Isolamos o último dígito usando o resto da divisão por 10
        int ultimoDigito = n % 10;
        
        // RELAÇÃO DE CHAMADA DOS PASSOS:
        // Se o último dígito for igual ao procurado, somamos 1 ao resultado 
        // da chamada recursiva com o número reduzido (n / 10).
        // Caso contrário, somamos 0 e continuamos a busca.
        if (ultimoDigito == d) {
            return 1 + verificarOcorrencias(n / 10, d);
        } 
        else {
            return 0 + verificarOcorrencias(n / 10, d);
        }
    }
}