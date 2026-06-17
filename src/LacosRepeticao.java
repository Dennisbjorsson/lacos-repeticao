import java.util.Scanner;

public class LacosRepeticao {

    public static void main (String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite seu nome:");
        String nome = scanner.nextLine();

        System.out.println("Digite um número positivo:");
        int numero = scanner.nextInt();


        System.out.println("Crescente:");
        for (int contador = 0; contador <= numero; contador++) {
            System.out.println(contador);
        }


        System.out.println("Decrescente:");
        for (int contador = numero; contador >= 0; contador--) {
            System.out.println(contador);
        }

        // Verifica o tamanho do nome
        if (nome.length() > 6) {

            System.out.println(" Seu nome repetido " + numero + " vezes:");

            for (int nomeContador = 0; nomeContador < numero; nomeContador++) {
                System.out.println(nome);
            }

        } else {

            System.out.println("Nome:");
            System.out.println(nome);

        }

        scanner.close();
    }
}


