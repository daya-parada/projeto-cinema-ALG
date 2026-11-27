package cinema;
import java.io.File;
import java.io.FileNotFoundException;
import java.sql.SQLOutput;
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

    public static void leFicheiroNaConsola(String caminho) throws FileNotFoundException {
        File file = new File(caminho); //cria ou acessa o file
        Scanner sc = new Scanner(file); //cria o scanner e o associa ao file

        while (sc.hasNextLine()) { // enquanto houver linhas
            String linha = sc.nextLine(); // le a linha no file
            System.out.println(linha); // imprime a linha na consola
        }
        sc.close(); //fecha o file
    }

    public static void menuFicheiros() throws FileNotFoundException {
        int opcaoFicheiro = 0;

        do {
            System.out.println("                 Consultar Ficheiros                ");
            System.out.println("----------------------------------------------------");
            System.out.println("Que Ficheiro deseja consultar?");
            System.out.println("----------------------------------------------------");
            System.out.println("[1] GrandeEcra_AdminLogin.csv");
            System.out.println("[2] GrandeEcra_Bilhetes.csv");
            System.out.println("[3] GrandeEcra_Cartaz.txt");
            System.out.println("[4] GrandeEcra_Copyright.txt");
            System.out.println("[5] GrandeEcra_Filmes.csv");
            System.out.println("[6] GrandeEcra_Quiz.csv");
            System.out.println("[7] Sala_Mar.csv");
            System.out.println("[8] Sala_Sol.csv");
            System.out.println("[9] Sala_Terra.csv");
            System.out.println("[0] Retornar ao Menu da Equipa de Adminstração!");
            System.out.println("----------------------------------------------------");
            opcaoFicheiro = Biblioteca.lerInteiro("Introduza uma opção válida: ");
            switch (opcaoFicheiro) {
                case 0:
                    System.out.println("OK! Escolheu retornar ao Menu da Adminstração...");
                    System.out.println("----------------------------------------------------");
                    break;
                case 1: //login
                    Biblioteca.leFicheiroNaConsola("Files/GrandeEcra_AdminLogin.csv");
                    System.out.println("xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx");
                    System.out.println("                   Fim do Ficheiro                  ");
                    System.out.print("Prima ENTER para voltar ao Menu de Ficheiros...");
                    input.nextLine();
                    System.out.println("----------------------------------------------------");
                    break;
                case 2: //bilhetes
                    Biblioteca.leFicheiroNaConsola("Files/GrandeEcra_Bilhetes.csv");
                    break;
                case 3: //cartaz
                    Biblioteca.leFicheiroNaConsola("Files/GrandeEcra_Cartaz.txt");
                    break;
                case 4: //copyright
                    Biblioteca.leFicheiroNaConsola("Files/GrandeEcra_Copyright.txt");
                    break;
                case 5: //filmes
                    Biblioteca.leFicheiroNaConsola("Files/GrandeEcra_Filmes.csv");
                    break;
                case 6: //quiz
                    Biblioteca.leFicheiroNaConsola("Files/GrandeEcra_Quiz.csv");
                    break;
                case 7: //salaMar
                    Biblioteca.leFicheiroNaConsola("Files/Sala_Mar.csv");
                    break;
                case 8: //salaSol
                    Biblioteca.leFicheiroNaConsola("Files/Sala_Sol.csv");
                    break;
                case 9: //salaTerra
                    Biblioteca.leFicheiroNaConsola("Files/Sala_Terra.csv");
                    break;
                default:
                    System.out.println("Ooops! Esta opção é inválida.");
                    System.out.println("O Menu dos Ficheiros será agora reiniciado.");
                    System.out.println("----------------------------------------------------");
            }

        } while (opcaoFicheiro != 0);
    }

}
