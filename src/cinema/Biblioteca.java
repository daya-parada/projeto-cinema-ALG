package cinema;

import java.util.Scanner;

public class Biblioteca {
    static Scanner input = new Scanner(System.in);

    /**
     * Solicita repetidamente um input ao utilizador, até que seja um inteiro
     * @param mensagem
     * @return numero inteiro input
     */
    public static int lerInteiro(String mensagem) {
        System.out.print(mensagem);
        while (!input.hasNextInt()) {
            System.out.print("Ooops! Esta opção é inválida. Tente novamente! " + mensagem);
            input.next(); // descarta o que foi escrito
        }
        int valor = input.nextInt();
        input.nextLine(); // limpa o Enter
        return valor;
    }

}
