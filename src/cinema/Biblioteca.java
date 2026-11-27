package cinema;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Biblioteca {
    static Scanner input = new Scanner(System.in);

    /**
     * Solicita repetidamente um input ao utilizador, até que seja um inteiro
     * @param mensagem
     * @return O numero inteiro introduzido pelo utilizador
     */
    public static int lerInteiro(String mensagem) {
        System.out.print(mensagem);
        while (!input.hasNextInt()) { //enquanto nao for numero inteiro
            System.out.print("Ooops! Esta opção é inválida. Tente novamente! " + mensagem);
            input.next(); // descarta o que foi escrito
        }

        int valor = input.nextInt();
        input.nextLine(); // limpa o enter pra que próxima leitura não venha vazia
        return valor; //retorna o inteiro
    }

    public static void primaEnter() {
        System.out.println("----------------------------------------------------");
        System.out.print("Prima ENTER para voltar ao menu...");
        input.nextLine();
    }

    /**
     * Função que imprime uma mensagem de retorno ao menu principal
     */
    public static void encerraMenu()  {
        System.out.println("Serás redirecionado ao Menu Principal...");
        System.out.println("----------------------------------------------------");
    }

    public static void solicitaLogin() throws FileNotFoundException {
        System.out.println("----------------------------------------------------");
        System.out.println("-- Menu restrito! Por favor, efetue o login!      --");
        System.out.println("----------------------------------------------------");
        System.out.print("Username: ");
        String utilizador = input.nextLine();
        System.out.print("Password: ");
        String password = input.nextLine();

        if (Biblioteca.validaUtilizador("Files/GrandeEcra_AdminLogin.csv", utilizador, password)) {
            System.out.println("----------------- Acesso permitido! ----------------");
            Menus.adminMenu();
        }
        else {
            System.out.println("------------------ Acesso negado! ------------------");
            System.out.println("Ooops! Login ou password incorretos.");
            Biblioteca.primaEnter(); //solicita ENTER para continuar
            System.out.println("----------------------------------------------------");
        }
    }

    public static void leFicheiroImprimeNaConsola(String caminho) throws FileNotFoundException {
        File file = new File(caminho); //cria ou acessa o file
        Scanner sc = new Scanner(file); //cria o scanner e o associa ao file

        while (sc.hasNextLine()) { // enquanto houver linhas
            String linha = sc.nextLine(); // le a linha no file
            System.out.println(linha); // imprime a linha na consola
        }
        sc.close(); //fecha o file
    }


    /**
     *
     * @param caminho
     * @param utilizador
     * @param password
     * @return true quando o utilizador && password são iguais as do ficheiro
     * @throws FileNotFoundException
     */
    public static boolean validaUtilizador(String caminho, String utilizador, String password) throws FileNotFoundException {
        File ficheiro = new File(caminho); //acessa o ficheiro
        Scanner sc = new Scanner(ficheiro); //cria o scanner e o associa ao ficheiro

        while (sc.hasNextLine()) { //enquanto houver linhas
            String[] loginFicheiro = sc.nextLine().split(";"); // cria um array chamado loginFicheiro, separando indices por ";"
            if (loginFicheiro[0].equals(utilizador) && loginFicheiro[1].equals(password)) { //coluna0 = utilizador, coluna1 = password
                sc.close(); //fecha o ficheiro imediatamente se true
                return true;
            } //basta uma vez o if true, pra que seja sempre true
        }
        sc.close(); //fecha o ficheiro
        return false; //apenas se o if do ciclo while acima nunca der true
    }


    public static void menuListaDeFicheiros() throws FileNotFoundException {
        int opcaoFicheiro = 0;
        do {
            System.out.println("----------------------------------------------------");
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
                    Biblioteca.leFicheiroImprimeNaConsola("Files/GrandeEcra_AdminLogin.csv");
                    break;
                case 2: //bilhetes
                    Biblioteca.leFicheiroImprimeNaConsola("Files/GrandeEcra_Bilhetes.csv");
                    break;
                case 3: //cartaz
                    Biblioteca.leFicheiroImprimeNaConsola("Files/GrandeEcra_Cartaz.txt");
                    break;
                case 4: //copyright
                    Biblioteca.leFicheiroImprimeNaConsola("Files/GrandeEcra_Copyright.txt");
                    break;
                case 5: //filmes
                    Biblioteca.leFicheiroImprimeNaConsola("Files/GrandeEcra_Filmes.csv");
                    break;
                case 6: //quiz
                    Biblioteca.leFicheiroImprimeNaConsola("Files/GrandeEcra_Quiz.csv");
                    break;
                case 7: //salaMar
                    Biblioteca.leFicheiroImprimeNaConsola("Files/Sala_Mar.csv");
                    break;
                case 8: //salaSol
                    Biblioteca.leFicheiroImprimeNaConsola("Files/Sala_Sol.csv");
                    break;
                case 9: //salaTerra
                    Biblioteca.leFicheiroImprimeNaConsola("Files/Sala_Terra.csv");
                    break;
                default:
                    System.out.println("Ooops! Esta opção não é válida.");
                    System.out.println("O Menu dos Ficheiros será agora reiniciado.");
            }
            if (opcaoFicheiro >= 1 && opcaoFicheiro <= 9) { // imprime depois de imprimir um ficheiro
                System.out.println("xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx");
                System.out.println("                   Fim do Ficheiro                  ");
                Biblioteca.primaEnter();
            }

        } while (opcaoFicheiro != 0);
    }

    /**
     * Função que imprime corretamente valores em euros
     * @param mensagem
     * @param valor
     */
    public static void imprimeEuros(String mensagem, double valor) {
        int converteParaCentimos = (int) (valor * 100 + 0.5); // converte tudo pra centimos e arredonda o valor
        int euros = converteParaCentimos / 100;
        int centimos = converteParaCentimos % 100; // resto = os centimos

        if (centimos < 10) { //adiciona um 0 extra na consola, aos valores que apresentam centimos menores que 10, ex: 20.05 EUR
            System.out.println(mensagem + euros + ".0" + centimos + " EUR");
        } else {
            System.out.println(mensagem + euros + "." + centimos + " EUR");
        }
    }

    /**
     * Função que itera o ficheiro bilhetes.csv e calcula o total de bilhetes,
     * a receita total e a média dos bilhetes e, em seguida os imprime na consola.
     * @throws FileNotFoundException
     */
    public static void estatisticasGeraisDeVendas() throws FileNotFoundException {
        File ficheiro = new File("Files/GrandeEcra_Bilhetes.csv"); //acessa o ficheiro Bilhetes
        Scanner sc = new Scanner(ficheiro); //cria o scanner e o associa ao ficheiro

        int totalBilhetes = 0;
        double receitaTotal =0;

        if (sc.hasNextLine()) {
            sc.nextLine();
        } // salta o cabecalho

        while(sc.hasNextLine()) { //enquanto houver linhas
            String[] bilhetes = sc.nextLine().split(";"); //cria array separado por ";"
            totalBilhetes ++; //incrementa o número de linhas
            receitaTotal += Double.parseDouble(bilhetes[10]); //soma os valores double da coluna valor
        }
        sc.close();

        double mediaBilhetes = receitaTotal/totalBilhetes;
        if (totalBilhetes <= 0) {
            totalBilhetes = 0;
            receitaTotal = 0;
            mediaBilhetes = 0;
        } //se nao existirem bilhetes, retorna 0 nos 3

        // Imprime os resultados na consola
        System.out.println("Total de Bilhetes Vendidos: " + totalBilhetes);
        Biblioteca.imprimeEuros("Receita Total: ", receitaTotal);
        Biblioteca.imprimeEuros("Valor médio por bilhete: ", mediaBilhetes);
    }
}
