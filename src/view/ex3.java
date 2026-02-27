
package view;

import java.util.Scanner;


public class ex3 {

    public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
	
		System.out.print("Digite uma palavra para inverter:");
        String entrada = entrada.nextLine();
        
        if (entrada != null && !entrada.isEmpty()) {
            String resultado = inverter(entrada);
            System.out.println("Entrada: " + entrada);
            System.out.println("Saída: " + resultado);
        }
	
	entrada.close();
    }

    public static String inverter(String s) {
        // CONDIÇÃO DE PARADA:
        // Quando a String tiver apenas 1 caractere (ou estiver vazia), 
        // ela já está "invertida". Retornamos a própria String para encerrar.
        if (s.length() <= 1) {
            return s;
        }

        // FUNÇÃO PARA O TERMO N EM FUNÇÃO DO TERMO ANTERIOR:
        // Pegamos o último caractere da String atual e o concatenamos com o 
        // resultado da função 'inverter' aplicada ao restante da String (do início ao penúltimo).
        // Exemplo: inverter("teste") = "e" + inverter("test")
        return s.substring(s.length() - 1) + inverter(s.substring(0, s.length() - 1));
    }
}
