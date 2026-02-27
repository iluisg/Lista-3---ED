package view;

import java.util.Scanner;

public class ex5 {

    public static void main(String[] args) {
	Scanner entrada = new Scanner(System.in)
	
	System.out.print("Digite a posição da série de Fibonacci (até 20):");
        String input = entrada.nextString();
        
        if (input != null) {
            int n = Integer.parseInt(input);
            
            // Validação da entrada na Main (limitada a 20 conforme o enunciado)
            if (n >= 1 && n <= 20) {
                int resultado = calcularFibonacci(n);
                System.out.println("O valor na posição " + n + " da série de Fibonacci é: " + resultado);
            } else {
                System.out.println("Erro: A posição deve estar entre 1 e 20.");
            }
        }
    }

    public static int calcularFibonacci(int n) {
        // 1. CONDIÇÃO DE PARADA:
        // Conforme a definição Fib(n) = 1 se n=1 ou n=2.
        // Isso interrompe a ramificação da árvore recursiva.
        if (n == 1 || n == 2) {
            return 1;
        }

        // 2. RELAÇÃO DE CHAMADA DOS PASSOS:
        // Para n > 2, o valor é a soma dos dois termos anteriores: Fib(n-1) + Fib(n-2).
        // Isso cria uma estrutura de árvore na memória até atingir as bases (1 ou 2).
        else {
            return calcularFibonacci(n - 1) + calcularFibonacci(n - 2);
        }
    }
}