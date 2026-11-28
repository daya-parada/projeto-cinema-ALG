package cinema;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.PrintWriter;

public class Biblioteca {
    static Scanner input = new Scanner(System.in);

    /**
     * Solicita repetidamente um input ao utilizador, até que seja um inteiro
     *
     * @param mensagem texto que solicita um input ao utilizador
     * @return O número inteiro (válido) introduzido pelo utilizador
     */
    public static int leInteiro(String mensagem) {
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
     * Le um ficheiro e imprime todo o seu conteúdo na consola, linha a linha,
     * incluindo o cabeçalho.
     *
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
     * Imprime uma mensagem a ser apresentada no "case 0" dos menus e submenus switch case do programa.
     */
    public static void encerraMenu() {
        System.out.println("Encerrando este menu...");
        System.out.println("----------------------------------------------------");
    }

    /**
     * Imprime uma mensagem a ser apresentada no "default" dos menus e submenus switch case do programa.
     */
    public static void mensagemMenuDefault() {
        System.out.println("Ooops! Esta opção não é válida.");
        System.out.println("Tente outra vez!");
    }

    /**
     * Pausa o programa até que o utilizador carregue ENTER
     */
    public static void primaEnter() {
        System.out.println("____________________________________________________");
        System.out.print("Prima ENTER para voltar ao menu ");
        input.nextLine();
    }


    /**
     * Verifica se o par login && password existem numa linha do ficheiro GrandeEcra_AdminLogin.csv
     *
     * @param utilizador input login a ser introduzido pelo utilizador
     * @param password   input password a ser introduzido pelo utilizador
     * @return true quando o par login && password correspondem a uma linha do ficheiro, false caso contrário
     * @throws FileNotFoundException se o ficheiro não existir
     */
    public static boolean validaLoginPassword(String utilizador, String password) throws FileNotFoundException {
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
     * Solicita o login e a password ao utilizador, e os valida através do método validaLoginPassword.
     * Se validados, abre o Menu do Administrador.
     * Caso não validados, mostra uma mensagem, pausa e volta ao Menu Principal
     *
     * @throws FileNotFoundException – se o ficheiro não existir
     */
    public static void solicitaAutenticacao() throws FileNotFoundException {
        System.out.println("-- Menu restrito! Por favor, efetue o login!      --");
        System.out.println("----------------------------------------------------");
        System.out.print("Login: ");
        String utilizador = input.nextLine();
        System.out.print("Password: ");
        String password = input.nextLine();

        if (Biblioteca.validaLoginPassword(utilizador, password)) {
            System.out.println("----------------- Acesso permitido! ----------------");
            Menus.adminMenu(); //abre o menu
        } else {
            System.out.println("------------------ Acesso negado! ------------------");
            System.out.println("Ooops! Login ou password incorretos.");
            Biblioteca.primaEnter(); //pausa (solicita ENTER para voltar ao menu)
            System.out.println("----------------------------------------------------");
        }
    }

    /**
     * Função que imprime corretamente valores em euros, sempre com 2 casa decimais
     *
     * @param mensagem texto que aparece antes do valor (Ex: "Total: ")
     * @param valor    valor em euros a imprimir
     */
    public static void imprimeEuros(String mensagem, double valor) {
        int converteParaCentimos = (int) (valor * 100 + 0.5); // converte tudo para centimos e arredonda o valor
        int euros = converteParaCentimos / 100;
        int centimos = converteParaCentimos % 100; // resto = os centimos

        if (centimos < 10) { // acrescenta o 0 nos centimos menores que 10, ex: 20,05 EUR
            System.out.println(mensagem + euros + ",0" + centimos + " EUR");
        } else {
            System.out.println(mensagem + euros + "," + centimos + " EUR");
        }
    }

    /**
     * Submenu do menu de clientes, que solicita o género a ser pesquisado ao utilizador
     * e devolve o método buscaFilmeGenero(). Repete até o utilizador introduzir "0" ou "sair"
     * @throws FileNotFoundException se o ficheiro não existir
     */
    public static void consultaGenero() throws FileNotFoundException {
        String opcaoGenero;
        do {
            System.out.println("----------------------------------------------------");
            System.out.println("              Buscar Filmes por Género              ");
            System.out.println("----------------------------------------------------");
            System.out.println("Que Género deseja consultar?");
            System.out.println("----------------------------------------------------");
            System.out.println("Ação");
            System.out.println("Animação");
            System.out.println("Aventura");
            System.out.println("Comédia");
            System.out.println("Drama");
            System.out.println("Fantasia");
            System.out.println("Ficção Científica");
            System.out.println("Romance");
            System.out.println("Terror");
            System.out.println("____________________________________________________");
            System.out.println("[0] Retornar ao Menu do Cliente!");
            System.out.println("----------------------------------------------------");
            System.out.print("Introduza o género: ");
            opcaoGenero = Biblioteca.input.nextLine().toLowerCase();

            switch (opcaoGenero) {
                case "0":
                case "sair":
                    System.out.println("Escolheu Retornar");
                    Biblioteca.encerraMenu();
                    break;
                case "acao":
                case "ação":
                case "acão":
                case "açao":
                    Biblioteca.buscaFilmeGenero("Acao");
                    break;
                case "animacao":
                case "animação":
                case "animacão":
                case "animaçao":
                    Biblioteca.buscaFilmeGenero("Animacao");
                    break;
                case "aventura":
                    Biblioteca.buscaFilmeGenero("Aventura");
                    break;
                case "comedia":
                case "comédia":
                    Biblioteca.buscaFilmeGenero("Comedia");
                    break;
                case "drama":
                    Biblioteca.buscaFilmeGenero("Drama");
                    break;
                case "fantasia":
                    Biblioteca.buscaFilmeGenero("Fantasia");
                    break;
                case "ficcao cientifica":
                case "ficção cientifica":
                case "ficcão cientifica":
                case "ficçao cientifica":
                case "ficcao cientifíca":
                case "ficção cientifíca":
                case "ficcão cientifíca":
                case "ficçao cientifíca":
                    Biblioteca.buscaFilmeGenero("Ficcao Cientifica");
                    break;
                case "romance":
                    Biblioteca.buscaFilmeGenero("Romance");
                    break;
                case "terror":
                    Biblioteca.buscaFilmeGenero("Terror");
                    break;
                default:
                    Biblioteca.mensagemMenuDefault();

            }
        } while (!opcaoGenero.equals("0") && !opcaoGenero.equals("sair"));
    }

    /**
     * Le o ficheiro GrandeEcra_Filmes.csv e imprime informações de filmes filtrados por género.
     * @param genero genero a ser escolhido pelo utilizador
     * @throws FileNotFoundException se o ficheiro não existir
     */
    public static void buscaFilmeGenero(String genero) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("Ficheiro/GrandeEcra_Filmes.csv"));
        sc.nextLine(); //pula o cabeçalh

        int contador=0;
        while (sc.hasNextLine()) {
            String linha = sc.nextLine();
            String[] filme = linha.split(";");

            // se pertence ao genero, imprime as informações correspondentes
            if (filme[2].equalsIgnoreCase(genero)) {
                contador++;
                System.out.println("Título: " + filme[1]);
                System.out.println("Realizador: " + filme[3]);
                System.out.println("Ano: " + filme[4]);
                System.out.println("Duração: " + filme[5] + " minutos");
                System.out.println("Idade mínima: " + filme[6] + " | Classificação: " + filme[7]);
                System.out.println();
                System.out.println("----------------------------------------------------");
            }
        }
        sc.close();

        if (contador == 0) {
            System.out.println("Não foram encontrados filmes do género " + genero + ".");
        } else {
            System.out.println("Foram apresentados " + contador + " filmes do género " + genero);
        }
        Biblioteca.primaEnter();
    }

     /**
     * Submenu do Menu da Equipa de Administração, que apresenta 9 opções com os ficheiros do projeto e imprime o ficheiro escolhido.
     * Repete até que utilizador introduza 0.
     * @throws FileNotFoundException se o ficheiro não existir
     */
    public static void consultaFicheiros() throws FileNotFoundException {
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
            opcaoFicheiro = Biblioteca.leInteiro("Introduza uma opção válida: ");

            if (opcaoFicheiro !=0) { // cabecalho do ficheiro
                System.out.println("xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx");
                System.out.println("                  Início do Ficheiro                ");
                System.out.println("____________________________________________________");
            }

            switch (opcaoFicheiro) {
                case 0:
                    System.out.println("Escolheu Retornar");
                    Biblioteca.encerraMenu();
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
                    Biblioteca.mensagemMenuDefault();

            }
            if (opcaoFicheiro >= 1 && opcaoFicheiro <= 9) { // imprime rodapé, se a opcao foi valida
                System.out.println("xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx");
                System.out.println("                   Fim do Ficheiro                  ");
                Biblioteca.primaEnter();
            }

        } while (opcaoFicheiro != 0);
    }

    /**
     * Cria ou substitui o conteúdo de um ficheiro (Ex Sala_Mar.csv), com uma matriz[][]
     * @param caminho localização do ficheiro a ser alterado
     * @param matriz matriz com a ocupacao dos lugares da sala
     * @throws FileNotFoundException se o ficheiro não existir
     */
    public static void escreveMatrizSala(String caminho, int[][] matriz) throws FileNotFoundException {
        PrintWriter pw = new PrintWriter(caminho); // abre o ficheiro

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) { // corresponde ao lugar/assento
                pw.print(matriz[i][j]);

                if (j <matriz[i].length - 1) {
                    pw.print(";");
                }
            }
            pw.println(); //muda de linha
        }
        pw.close(); //fecha o ficheiro
    }

    /**
     * Le o ficheiro de ocupação de uma sala (Ex:Ficheiro/Sala_Mar.csv) e cria a matriz do ficheiro
     * @param caminho localização do ficheiro da sala
     * @param linhas filas da sala de cinema
     * @param colunas colunas da sala de cinema
     * @return uma matriz que mostra a ocupação da sala
     * @throws FileNotFoundException se o ficheiro não existir
     */
    public static int[][] leMatrizSala(String caminho, int linhas, int colunas) throws FileNotFoundException {
        int[][] matriz = new int[linhas][colunas];
        Scanner sc = new Scanner(new File(caminho));

        for (int i = 0; i < linhas; i++) {
            String[] fila = sc.nextLine().split(";");
            for (int j = 0; j < colunas; j++) {
                matriz[i][j] = Integer.parseInt(fila[j]);
            }
        }
        sc.close();
        return matriz;
    }

    /**
     *
     * @throws FileNotFoundException se o ficheiro não existir
     */
    public static void resetSala(String caminho, String sala, int filas, int lugares) throws FileNotFoundException {

        // le o ficheiro da sala
        int[][] matriz = leMatrizSala(caminho, filas, lugares);

        //conta quantos lugares ocupados existem no ficheiro
        int contador = 0;
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < lugares; j++) {
                if (matriz[i][j] == 1) {
                    contador++;
                }
            }
        }

        //cabecalho
        System.out.println("----------------------------------------------------");
        System.out.println("--                    Atenção!                    --");
        System.out.println("----------------------------------------------------");
        System.out.println("A sala " + sala + " tem " + contador + " lugares ocupados");

        //confirmacao S/N
        System.out.println("-Tens a certeza de que deseja repor a sua ocupação?-");
        System.out.println("____________________________________________________");
        System.out.print("S/N ?: ");
        String confirmacao = input.nextLine();
        if (!confirmacao.equalsIgnoreCase("S")) {
            System.out.println("Operação cancelada. A Sala " + sala + " não foi alterada.");
            return;
        }

        //reescreve o matriz de ocupacao
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < lugares; j++) {
                matriz[i][j] = 0; // reescreve tudo para 0
            }
        }

        //reescreve o ficheiro da sala
        escreveMatrizSala(caminho, matriz); // PrintWriter

        //mensagem de confirmacao
        System.out.println("____________________________________________________");
        System.out.println("Está Feito!");
        System.out.println(contador + " lugares libertados.");
        System.out.println("Sala " + sala + ": " + (filas * lugares) + " lugares disponíveis de " + (filas * lugares) + ".");

    }

    /**
     *
     * @throws FileNotFoundException se o ficheiro não existir
     */
    public static void consultaSalaReset() throws FileNotFoundException {
        int opcaoSala;
        do {
            System.out.println("----------------------------------------------------");
            System.out.println("             Reset da Ocupação de Salas             ");
            System.out.println("----------------------------------------------------");
            System.out.println("-- Para qual Sala deseja fazer reset à ocupação? ---");
            System.out.println("----------------------------------------------------");
            System.out.println("[1] Sala Mar");
            System.out.println("[2] Sala Sol");
            System.out.println("[3] Sala Terra");
            System.out.println("____________________________________________________");
            System.out.println("[0] Retornar ao Menu da Equipa de Administração!");
            System.out.println("----------------------------------------------------");
            opcaoSala = Biblioteca.leInteiro("Introduza uma opção válida: ");
            switch (opcaoSala) {
                case 0:
                    System.out.println("Escolheu Retornar");
                    Biblioteca.encerraMenu(); //volta ao menu da administração
                    break;
                case 1:
                    Biblioteca.resetSala("Ficheiro/Sala_Mar_teste.csv", "Mar", 6, 8);
                    Biblioteca.primaEnter(); //pausa (solicita ENTER para continuar)
                    break;
                case 2:
                    Biblioteca.resetSala("Ficheiro/Sala_Sol_teste.csv", "Sol", 12, 16);
                    Biblioteca.primaEnter();
                    break;
                case 3:
                    Biblioteca.resetSala("Ficheiro/Sala_Terra_teste.csv", "Terra", 10, 12);
                    Biblioteca.primaEnter();
                    break;
                default:
                    Biblioteca.mensagemMenuDefault();
                    Biblioteca.primaEnter();
            }
        } while (opcaoSala != 0);
    }

    /**
     * Submenu do Menu da Equipa de Administração, que apresenta 3 opções de salas,
     * calcula e imprime o número de bilhetes vendidos e a receita total da sala escolhida.
     * A receita total é impressa atraves do método imprimeEuros.
     * Repete até que utilizador introduza 0.
     *
     * @throws FileNotFoundException se o ficheiro não existir
     */
    public static void consultaSalaReceita() throws FileNotFoundException {
        int opcaoSala;
        do {
            System.out.println("----------------------------------------------------");
            System.out.println("                   Consultar Salas                  ");
            System.out.println("----------------------------------------------------");
            System.out.println("Que Sala deseja consultar?");
            System.out.println("----------------------------------------------------");
            System.out.println("[1] Sala Mar");
            System.out.println("[2] Sala Sol");
            System.out.println("[3] Sala Terra");
            System.out.println("____________________________________________________");
            System.out.println("[0] Retornar ao Menu da Equipa de Administração!");
            System.out.println("----------------------------------------------------");
            opcaoSala = Biblioteca.leInteiro("Introduza uma opção válida: ");
            switch (opcaoSala) {
                case 0:
                    System.out.println("Escolheu Retornar");
                    Biblioteca.encerraMenu(); //volta ao menu da administração
                    break;
                case 1:
                    Biblioteca.receitaSala("Mar");
                    Biblioteca.primaEnter(); //pausa (solicita ENTER para continuar)
                    break;
                case 2:
                    Biblioteca.receitaSala("Sol");
                    Biblioteca.primaEnter(); //pausa (solicita ENTER para continuar)
                    break;
                case 3:
                    Biblioteca.receitaSala("Terra");
                    Biblioteca.primaEnter(); //pausa (solicita ENTER para continuar)
                    break;
                default:
                    Biblioteca.mensagemMenuDefault();
                    Biblioteca.primaEnter(); //pausa (solicita ENTER para continuar)
            }
        } while (opcaoSala != 0);
    }

    /**
     * Le o ficheiro GrandeEcra_Bilhetes.csv, calcula e imprime na consola:
     * o total de bilhetes vendidos, a receita total e o valor médio dos bilhetes.
     * Caso não existam bilhetes, mostra 0 nos três.
     * Valores em euro são impressos através do método imprimeEuros().
     *
     * @throws FileNotFoundException – se o ficheiro não existir
     */
    public static void estatisticasGeraisDeVendas() throws FileNotFoundException {
        File ficheiro = new File("Ficheiro/GrandeEcra_Bilhetes.csv"); //acessa o ficheiro Bilhetes
        Scanner sc = new Scanner(ficheiro); //cria o scanner e o associa ao ficheiro

        int totalBilhetes = 0;
        double receitaTotal = 0;

        if (sc.hasNextLine()) {
            sc.nextLine();
        } // salta o cabecalho

        while (sc.hasNextLine()) { //enquanto houver linhas
            String[] bilhetes = sc.nextLine().split(";"); //cria array separado por ";"
            totalBilhetes++; //incrementa o número de linhas
            receitaTotal += Double.parseDouble(bilhetes[10]); //soma os valores double da coluna valor
        }
        sc.close();

        double mediaBilhetes = receitaTotal / totalBilhetes;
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

    /** Le o ficheiro GrandeEcra_Bilhetes.csv, calcula e imprime na consola:
     * O total de bilhetes vendidos e a receita total para cada sala.
     * Caso não existam bilhetes para aquela sala, mostra 0.
     * Valores em euro são impressos através do método imprimeEuros().
     * @param sala opção escolhida pelo utilizador no menuSala()
     * @throws FileNotFoundException se o ficheiro não existir
     */
    public static void receitaSala(String sala) throws FileNotFoundException {
        File ficheiro = new File("Ficheiro/GrandeEcra_Bilhetes.csv");
        Scanner sc = new Scanner(ficheiro);

        //contadores. obs: caso nao existam bilhetes, continua a 0 e imprime 0 no fim
        int bilhetesSala = 0;
        double receitaSala = 0;

        if (sc.hasNextLine()) {
            sc.nextLine();
        } // salta o cabecalho

        while (sc.hasNextLine()) { //enquanto houver linhas
            String[] ficheiroBilhetes = sc.nextLine().split(";");

            if (ficheiroBilhetes[6].equals(sala)) {
                bilhetesSala++;
                receitaSala += Double.parseDouble(ficheiroBilhetes[10]); //valor = coluna 10;
            }
        }
        sc.close();

        //imprime resultados
        System.out.println("____________________________________________________");
        System.out.println("Estatísticas de Vendas da Sala " + sala + ": ");
        System.out.println("Vendidos: " + bilhetesSala + " bilhetes");
        Biblioteca.imprimeEuros("Receita total: ", receitaSala);
    }

    /**
     * Le o ficheiro GrandeEcra_Bilhetes.csv, calcula e imprime na consola:
     * @param filme input solicitado ao utilizador
     * @throws FileNotFoundException se o ficheiro não existir
     */
    public static void receitaFilme(String filme) throws FileNotFoundException {
        File ficheiro = new File("Ficheiro/GrandeEcra_Bilhetes.csv");
        Scanner sc = new Scanner(ficheiro);
        int bilhetesFilme = 0;
        double receitaFilme = 0;
        String tituloFilme = "";

        if (sc.hasNextLine()) {
            sc.nextLine();
        } // salta o cabecalho

        //calcula estatísticas
        while (sc.hasNextLine()) {
            String[] ficheiroBilhetes = sc.nextLine().split(";");

            if (ficheiroBilhetes[5].equalsIgnoreCase(filme)) { //enquanto houver linhas
                tituloFilme = ficheiroBilhetes[5]; //index 5 = nome do filme
                bilhetesFilme++; //calcula a quantidade de bilhetes do filme
                receitaFilme += Double.parseDouble(ficheiroBilhetes[10]); //calcula a receita do filme
            }
        }
        sc.close();

        //imprime os resultados
        System.out.println("____________________________________________________");
        if (bilhetesFilme == 0) { // informa caso nenhuma venda tenha sido feita
            System.out.println("Não existe registo de vendas para este filme");
        } else {
            System.out.println("Estatísticas de Vendas do Filme " + tituloFilme + ": ");
            System.out.println("Vendidos: " + bilhetesFilme + " bilhetes");
            Biblioteca.imprimeEuros("Receita total: ", receitaFilme);
        }
    }

    /**
     *
     * @throws FileNotFoundException se o ficheiro não existir
     */
    public static void consultaFilme() throws FileNotFoundException {
        String tituloFilme;
        int opcaoFilme;
        do {
            System.out.println("----------------------------------------------------");
            System.out.println("                  Consultar Filmes                  ");
            System.out.println("----------------------------------------------------");
            System.out.println("Escolha uma opção:");
            System.out.println("----------------------------------------------------");
            System.out.println("[1] Buscar filme");
            System.out.println("____________________________________________________");
            System.out.println("[0] Retornar ao Menu da Equipa de Administração!");
            opcaoFilme = Biblioteca.leInteiro("Introduza uma opção válida: ");

            switch (opcaoFilme) {
                case 0:
                    System.out.println("Escolheu Retornar");
                    Biblioteca.encerraMenu(); //volta ao menu da administração
                    break;
                case 1:
                    System.out.println("----------------------------------------------------");
                    System.out.println("Por favor,");
                    System.out.println("Introduza o título do filme: ");
                    tituloFilme = Biblioteca.input.nextLine();

                    Biblioteca.receitaFilme(tituloFilme);

                    Biblioteca.primaEnter(); //pausa (solicita ENTER para continuar)
                    break;
                default:
                    Biblioteca.mensagemMenuDefault();
                    Biblioteca.primaEnter(); //pausa (solicita ENTER para continuar)
            }
        } while (opcaoFilme != 0); // repete o menu enquanto não optar por 0
    }

    /**
     *
     * @param caminho
     * @param sala
     * @param filas
     * @param lugares
     * @throws FileNotFoundException se o ficheiro não existir
     */

    public static void reservaBilhetes(String caminho, String sala, int filas, int lugares) throws FileNotFoundException {
        System.out.println("----------------------------------------------------");
        System.out.print("-- SALA " + sala);
        imprimeMapaAssentos(caminho, filas, lugares);

        // le o ficheiro da sala
        int[][] matriz = leMatrizSala(caminho, filas, lugares);

        // conta os lugares livres
        int livres = 0;
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < lugares; j++) {
                if (matriz[i][j] == 0) {
                    livres++;
                }
            }
        }

        // escreve no ficheiro
        //escreveMatrizSala(caminho, matriz);

    }

    /**
     * Submenu, utiliza o metodo reservaBilhetes()
     * @throws FileNotFoundException se o ficheiro não existir
     */
    public static void consultaSalaReserva() throws FileNotFoundException {
        int opcaoSala;
        do {
            System.out.println("----------------------------------------------------");
            System.out.println("                 Reservar Bilhetes                  ");
            System.out.println("----------------------------------------------------");
            System.out.println("-- Em que Sala deseja reservar?                   --");
            System.out.println("----------------------------------------------------");
            System.out.println("[1] Sala Mar");
            System.out.println("[2] Sala Sol");
            System.out.println("[3] Sala Terra");
            System.out.println("____________________________________________________");
            System.out.println("[0] Retornar ao Menu de Clientes!");
            System.out.println("----------------------------------------------------");
            opcaoSala = Biblioteca.leInteiro("Introduza uma opção válida: ");
            switch (opcaoSala) {
                case 0:
                    System.out.println("Escolheu Retornar");
                    Biblioteca.encerraMenu();
                    break;
                case 1:
                    Biblioteca.reservaBilhetes("Ficheiro/Sala_Mar_teste.csv", "Mar", 6, 8);
                    Biblioteca.primaEnter();
                    break;
                case 2:
                    Biblioteca.reservaBilhetes("Ficheiro/Sala_Sol_teste.csv", "Sol", 12, 16);
                    Biblioteca.primaEnter();
                    break;
                case 3:
                    Biblioteca.reservaBilhetes("Ficheiro/Sala_Terra_teste.csv", "Terra", 10, 12);
                    Biblioteca.primaEnter();
                    break;
                default:
                    Biblioteca.mensagemMenuDefault();
                    Biblioteca.primaEnter();
            }
        } while (opcaoSala != 0);
    }

    /**
     * Solicita e imprime 1)nome, 2)telefone e 3)email ao utilizador.
     */
    public static void novoRegisto() {
        System.out.println("----------------------------------------------------");
        System.out.println("                   Novo Registo                     ");
        System.out.println("----------------------------------------------------");
        System.out.println("-- Bem vindo!                                     --");
        System.out.println("Por favor, introduza a seguir as suas informações");

        System.out.print("Nome: ");
        String nome = input.nextLine();

        System.out.print("Contacto telefónico: ");
        String contacto = input.nextLine();

        System.out.print("e-mail: ");
        String email = input.nextLine();
        System.out.println("____________________________________________________");
        System.out.println("Suas informações foram registadas com sucesso!");
        System.out.println("Nome: " + nome);
        System.out.println("Contacto: " + contacto);
        System.out.println("e-mail: " + email);
    }

    /**
     *
     * @throws FileNotFoundException se o ficheiro não existir
     */
    public static void consultaMapaAssentos() throws FileNotFoundException {
        int opcaoSala;
        do {
            System.out.println("----------------------------------------------------");
            System.out.println("                  Consultar Lugares                 ");
            System.out.println("----------------------------------------------------");
            System.out.println("De que Sala deseja consultar os lugares?");
            System.out.println("----------------------------------------------------");
            System.out.println("[1] Sala Mar");
            System.out.println("[2] Sala Sol");
            System.out.println("[3] Sala Terra");
            System.out.println("____________________________________________________");
            System.out.println("[0] Retornar ao Menu de Clientes!");
            System.out.println("----------------------------------------------------");
            opcaoSala = Biblioteca.leInteiro("Introduza uma opção válida: ");
            switch (opcaoSala) {
                case 0:
                    System.out.println("Escolheu Retornar");
                    Biblioteca.encerraMenu(); //volta ao menu da administração
                    break;
                case 1:
                    System.out.println("----------------------------------------------------");
                    System.out.println("--------------------- SALA MAR ---------------------");
                    Biblioteca.imprimeMapaAssentos("Ficheiro/Sala_Mar_teste.csv", 6,8);
                    Biblioteca.primaEnter(); //pausa (solicita ENTER para continuar)
                    break;
                case 2:
                    System.out.println("----------------------------------------------------");
                    System.out.println("--------------------- SALA SOL ---------------------");
                    Biblioteca.imprimeMapaAssentos("Ficheiro/Sala_Sol_teste.csv", 12, 16);
                    Biblioteca.primaEnter(); //pausa (solicita ENTER para continuar)
                    break;
                case 3:
                    System.out.println("----------------------------------------------------");
                    System.out.println("--------------------- SALA TERRA -------------------");
                    Biblioteca.imprimeMapaAssentos("Ficheiro/Sala_Terra_teste.csv", 10, 12);
                    Biblioteca.primaEnter(); //pausa (solicita ENTER para continuar)
                    break;
                default:
                    Biblioteca.mensagemMenuDefault();
                    Biblioteca.primaEnter(); //pausa (solicita ENTER para continuar)
            }
        } while (opcaoSala != 0);
    }

    /**
     * Le um ficheiro de uma sala (Ex:Sala_Mar.csv), imprime um mapa de ocupação dos assentos com legendas.
     * Calcula e imprime 4 fatores: 1) lotação total, 2) número de lugares livres, 3) número de lugares ocupados e
     * 4) taxa de ocupação da sala.
     * @param caminho localização do ficheiro da sala
     * @param filas linhas da matriz da sala
     * @param lugares colunas da matriz da sala
     * @throws FileNotFoundException se o ficheiro não existir
     */
    public static void imprimeMapaAssentos(String caminho, int filas, int lugares) throws FileNotFoundException {
        System.out.println("____________________________________________________");
        System.out.println("----------------------- ECRA -----------------------");
        System.out.println();

        int [][] matrizAssentos = leMatrizSala(caminho, filas, lugares); //cria uma matriz com o ficheiro da sala

        // cabeçalho numérico das colunas
        System.out.print("  "); //margem esquerda
        for (int j = 1; j <= lugares; j++) {
            if (j < 10) {
                System.out.print(" " + j + " ");
            } else {
                System.out.print(j + " ");
            }
        }
        System.out.println();

        // filas com cabeçalho em string
        String[] letras = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "X", "Z"}; // array com a legenda das filas
        for (int i = 0; i < filas; i++) {
            System.out.print(letras[i] + " "); // imprime a letra legenda da fila
            for (int j = 0; j < lugares; j++) {
                if (matrizAssentos[i][j] == 1) {
                    System.out.print(" X "); // substitui 1 por X
                } else {
                    System.out.print(" O "); // substitui 0 por O
                }

            }
            System.out.println(); //espaço entre-filas
        }

        //legendas
        System.out.println("____________________________________________________");
        System.out.println("| O | Lugar Disponível           | X | Lugar Ocupado");
        System.out.println("____________________________________________________");

        //estatísticas
        int lugaresTotal = filas * lugares;
        int lugaresOcupados = 0;
        for (int i = 0; i < filas; i++) { // percorre as filas
            for (int j = 0; j < lugares; j++) { // percorre as colunas
                if (matrizAssentos[i][j] == 1) { // 1 = ocupado
                    lugaresOcupados++; // acrescenta
                }
            }
        }
        int taxaOcupacao = lugaresOcupados * 100 / lugaresTotal;

        System.out.println("Lotação Total: " + lugaresTotal);
        System.out.println("Lugares Ocupados: " + lugaresOcupados);
        System.out.println("Lugares Livres: " + (lugaresTotal - lugaresOcupados));
        System.out.println("Taxa de Ocupação: " + taxaOcupacao + " %");
    }
}



