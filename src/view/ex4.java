//4. Criar uma aplicação em Java que tenha uma função recursiva que, recebendo um número inteiro, converta para binário. Entrada limitada a 2000. 
//• O Código deve apresentar, em formato de comentário, como foi definida a condição de parada; 
//• O Código deve apresentar, em formato de comentário, como foi definida a relação de chamada dos passos; 
//* Considere usar a saída da função recursiva como String 
//** Para converter uma variável inteira para String, fazer: 
//int n = 10; String s = String.valueOf(n); 

package view;

import java.util.Scanner;

public class ex4 {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		System.out.print("Digite um número inteiro (máx 2000):");
		String input = entrada.nextString();
        
        	if (input != null) {
            		int numero = Integer.parseInt(input);
            
            	if (numero >= 0 && numero <= 2000) {
                	String resultado = converterParaBinario(numero);
                	
                	if (numero == 0) resultado = "0";
                	System.out.println("O número " + numero + " em binário é: " + resultado);
            	} 
           else {
                	System.out.println("Erro: Entrada fora do limite permitido (0 a 2000).");
            	}
        	}
	entrada.close();
}

    public static String converterParaBinario(int n) {
        // 1. CONDIÇÃO DE PARADA:
        // Quando o quociente da divisão chega a 0, não há mais o que dividir.
        // Retornamos uma String vazia para encerrar a concatenação.
        if (n == 0) {
            return "";
        }

        // 2. RELAÇÃO DE CHAMADA DOS PASSOS (Termo n em função do anterior):
        // Chamamos a função novamente com o quociente da divisão por 2 (n / 2)
        // e concatenamos o resto da divisão (n % 2) ao FINAL da String resultante.
        // Isso garante que o primeiro resto calculado seja o último na String final.
        return converterParaBinario(n / 2) + String.valueOf(n % 2);
    }
}