package cinema;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Biblioteca {
    static Scanner input = new Scanner(System.in);

    /**
     * Solicita repetidamente um input ao utilizador, até que seja um inteiro
     * @param mensagem texto que solicita um input ao utilizador
     * @return O número inteiro (válido) introduzido pelo utilizador
     */
    public static int lerInteiro(String mensagem) {
        System.out.print(mensagem);
        while (!input.hasNextInt()) { //enquanto não for um número inteiro
            System.out.print("Ooops! Esta opção não é válida. Tente outra vez!");
            System.out.print(mensagem);
            input.next(); // descarta o input do utilizador
        }

        int valor = input.nextInt();
        input.nextLine(); // limpa o enter para que próxima leitura não venha vazia
        return valor;
    }

    /**
     * Pausa o programa até o utilizador carregar ENTER
     */
    public static void primaEnter() {
        System.out.println("____________________________________________________");
        System.out.print("Prima ENTER para voltar ao menu ");
        input.nextLine();
    }

    /**
     * Imprime uma mensagem de retorno ao menu principal
     */
    public static void encerraMenu()  {
        System.out.println("Serás redirecionado ao Menu Principal...");
        System.out.println("----------------------------------------------------");
    }

    /**
     * Verifica se o par login && password existem numa linha do ficheiro GrandeEcra_AdminLogin.csv
     * @param utilizador input login a ser introduzido pelo utilizador
     * @param password input password a ser introduzido pelo utilizador
     * @return true quando o par login && password correspondem a uma linha do ficheiro, false caso contrário
     * @throws FileNotFoundException se o ficheiro não existir
     */
    public static boolean validaUtilizador(String utilizador, String password) throws FileNotFoundException {
        File ficheiro = new File("Ficheiro/GrandeEcra_AdminLogin.csv"); //acessa o ficheiro
        Scanner sc = new Scanner(ficheiro); // scanner que le o ficheiro

        while (sc.hasNextLine()) { //enquanto houver linhas
            String[] loginFicheiro = sc.nextLine().split(";"); // cria um array chamado loginFicheiro, separando os indices por ";"
            if (loginFicheiro[0].equals(utilizador) && loginFicheiro[1].equals(password)) { // indice 0 = utilizador, indice 1 = password
                sc.close(); // fecha o ficheiro
                return true; // se encontrar o par, não precisa de ler outras linhas
            }
        }
        sc.close(); // fecha o ficheiro
        return false; // apenas se o if logo a cima nunca der true
    }

    /**
     * Solicita login e password ao utilizador, e os valida através do método validaUtilizador.
     * Se validados, abre o Menu do Administrador.
     * Caso não validados, mostra uma mensagem, pausa e volta ao Menu Principal
     * @throws FileNotFoundException – se o ficheiro não existir
     */
    public static void solicitaLogin() throws FileNotFoundException {
        System.out.println("----------------------------------------------------");
        System.out.println("-- Menu restrito! Por favor, efetue o login!      --");
        System.out.println("----------------------------------------------------");
        System.out.print("Login: ");
        String utilizador = input.nextLine();
        System.out.print("Password: ");
        String password = input.nextLine();

        if (Biblioteca.validaUtilizador(utilizador, password)) {
            System.out.println("----------------- Acesso permitido! ----------------");
            Menus.adminMenu(); //abre o menu
        }
        else {
            System.out.println("------------------ Acesso negado! ------------------");
            System.out.println("Ooops! Login ou password incorretos.");
            Biblioteca.primaEnter(); //pausa (solicita ENTER para voltar ao menu)
            System.out.println("----------------------------------------------------");
        }
    }

    /**
     * Le um ficheiro e imprime todo o seu conteúdo na consola, linha a linha,
     * incluindo o cabeçalho.
     * @param caminho localização do ficheiro a imprimir na consola
     * @throws FileNotFoundException – se o ficheiro não existir
     */
    public static void leFicheiroImprimeNaConsola(String caminho) throws FileNotFoundException {
        File ficheiro = new File(caminho); //acessa o ficheiro
        Scanner sc = new Scanner(ficheiro); //cria o scanner e o associa ao ficheiro

        while (sc.hasNextLine()) { // enquanto houver linhas
            String linha = sc.nextLine(); // le uma linha no file
            System.out.println(linha); // imprime a linha na consola
        }
        sc.close(); //fecha o ficheiro
    }

    /**
     * Submenu do Menu da Equipa de Administração, que apresenta 9 opções com os ficheiros do projeto e imprime o ficheiro escolhido.
     * Repete até que utilizador introduza 0.
     * @throws FileNotFoundException – se o ficheiro não existir
     */
    public static void menuListaDeFicheiros() throws FileNotFoundException {
        int opcaoFicheiro;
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
            System.out.println("____________________________________________________");
            System.out.println("[0] Retornar ao Menu da Equipa de Administração!");
            System.out.println("----------------------------------------------------");
            opcaoFicheiro = Biblioteca.lerInteiro("Introduza uma opção válida: ");

            switch (opcaoFicheiro) {
                case 0:
                    System.out.println("Escolheu Retornar");
                    System.out.println("----------------------------------------------------");
                    break;
                case 1: //login
                    Biblioteca.leFicheiroImprimeNaConsola("Ficheiro/GrandeEcra_AdminLogin.csv");
                    break;
                case 2: //bilhetes
                    Biblioteca.leFicheiroImprimeNaConsola("Ficheiro/GrandeEcra_Bilhetes.csv");
                    break;
                case 3: //cartaz
                    Biblioteca.leFicheiroImprimeNaConsola("Ficheiro/GrandeEcra_Cartaz.txt");
                    break;
                case 4: //copyright
                    Biblioteca.leFicheiroImprimeNaConsola("Ficheiro/GrandeEcra_Copyright.txt");
                    break;
                case 5: //filmes
                    Biblioteca.leFicheiroImprimeNaConsola("Ficheiro/GrandeEcra_Filmes.csv");
                    break;
                case 6: //quiz
                    Biblioteca.leFicheiroImprimeNaConsola("Ficheiro/GrandeEcra_Quiz.csv");
                    break;
                case 7: //salaMar
                    Biblioteca.leFicheiroImprimeNaConsola("Ficheiro/Sala_Mar.csv");
                    break;
                case 8: //salaSol
                    Biblioteca.leFicheiroImprimeNaConsola("Ficheiro/Sala_Sol.csv");
                    break;
                case 9: //salaTerra
                    Biblioteca.leFicheiroImprimeNaConsola("Ficheiro/Sala_Terra.csv");
                    break;
                default:
                    System.out.println("Ooops! Esta opção não é válida.");
                    System.out.println("O Menu dos Ficheiros será agora reiniciado.");
            }
            if (opcaoFicheiro >= 1 && opcaoFicheiro <= 9) { // apresenta a pausa primaEnter se já mostrou um ficheiro
                System.out.println("xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx");
                System.out.println("                   Fim do Ficheiro                  ");
                Biblioteca.primaEnter(); //solicita ENTER para voltar
            }

        } while (opcaoFicheiro != 0);
    }

    /**
     * Função que imprime corretamente valores em euros, sempre com 2 casa decimais
     * @param mensagem texto que aparece antes do valor
     * @param valor valor em euros a imprimir
     */
    public static void imprimeEuros(String mensagem, double valor) {
        int converteParaCentimos = (int) (valor * 100 + 0.5); // converte tudo para centimos e arredonda o valor
        int euros = converteParaCentimos / 100;
        int centimos = converteParaCentimos % 100; // resto = os centimos

        if (centimos < 10) { // acrescenta o 0 nos centimos menores que 10, ex: 20.05 EUR
            System.out.println(mensagem + euros + ".0" + centimos + " EUR");
        } else {
            System.out.println(mensagem + euros + "." + centimos + " EUR");
        }
    }

    /**
     * Le o ficheiro GrandeEcra_Bilhetes.csv, calcula e imprime na consola:
     * o total de bilhetes vendidos, a receita total e o valor médio dos bilhetes.
     * Caso não existam bilhetes, mostra 0 nos três.
     * Valores em euro são impressos através do método imprimeEuros
     * @throws FileNotFoundException – se o ficheiro não existir
     */
    public static void estatisticasGeraisDeVendas() throws FileNotFoundException {
        File ficheiro = new File("Ficheiro/GrandeEcra_Bilhetes.csv"); //acessa o ficheiro Bilhetes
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
