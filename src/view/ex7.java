import javax.swing.JOptionPane;

public class ex7 {
    public static void main(String[] args) {
        int numero = Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro:"));
        
        // Usamos o valor absoluto (Math.abs) para garantir que a soma 
        // funcione corretamente mesmo com números negativos.
        int n = Math.abs(numero);
        
        System.out.println("A soma dos dígitos de " + numero + " é: " + somarDigitos(n));
    }

    public static int somarDigitos(int n) {
        // 1. CONDIÇÃO DE PARADA:
        // Quando o número for menor que 10, ele possui apenas um dígito.
        // Retornamos o próprio valor para encerrar a pilha de somas.
        if (n < 10) {
            return n;
        }

        // 2. FUNÇÃO PARA O TERMO N EM FUNÇÃO DO TERMO ANTERIOR:
        // Pegamos o dígito mais à direita (n % 10) e somamos ao resultado
        // da chamada recursiva que processa o número "encurtado" (n / 10).
        // Exemplo: somarDigitos(123) = 3 + somarDigitos(12)
        else {
            return (n % 10) + somarDigitos(n / 10);
        }
    }
}