package view;

import javax.swing.JOptionPane;

public class ex6 {
    public static void main(String[] args) {
        int n = Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro (N):"));

        if (n >= 1) {
            System.out.println("O resultado da somatória é: " + somatoria(n));
        } else {
            System.out.println("Digite um número maior ou igual a 1.");
        }
    }

    // Função para calcular a somatória recursivamente
    public static double somatoria(int n) {
        // 1. CONDIÇÃO DE PARADA:
        // Quando n chega a 1, retornamos o primeiro termo da série (1 / 1! = 1).
        if (n == 1) {
            return 1.0;
        }
        // 2. RELAÇÃO DE CHAMADA DOS PASSOS:
        // O termo atual (1 / fatorial de n) somado à somatória dos termos anteriores (n-1).
        else {
            return (1.0 / fatorial(n)) + somatoria(n - 1);
        }
    }

    // Função auxiliar recursiva para calcular o fatorial (denominador)
    public static int fatorial(int n) {
        if (n <= 1) return 1;
        return n * fatorial(n - 1);
    }
}
