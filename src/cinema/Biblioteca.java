package cinema;
import java.io.File;
import java.io.FileNotFoundException;
import java.sql.SQLOutput;
import java.util.Scanner;
import java.io.PrintWriter;
import java.util.Random;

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
            System.out.println("Ooops! Esta opção não é válida. Tente outra vez!");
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
     * Imprime uma mensagem a ser apresentada no "case 0" de todos os menus do programa.
     */
    public static void encerraMenu() {
        System.out.println("Encerrando este menu...");
        System.out.println("--------------------------------------------------------");
    }

    /**
     * Imprime uma mensagem a ser apresentada no "default" dos menus do programa.
     */
    public static void mensagemMenuDefault() {
        System.out.println("Ooops! Esta opção não é válida.");
        System.out.println("Tente outra vez!");
    }

    /**
     * Pausa o programa até que o utilizador carregue ENTER
     */
    public static void primaEnter() {
        System.out.println("________________________________________________________");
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
        System.out.println("--  ( ͡• _•)  RESTRITO! Por favor, efetue o login!    --");
        System.out.println("⌀ --- ⌀ ----- ⌀ ----- ⌀ ----- ⌀ ----- ⌀ ----- ⌀ --- ⌀");
        System.out.print("Login: ");
        String utilizador = input.nextLine();
        System.out.print("Password: ");
        String password = input.nextLine();

        if (validaLoginPassword(utilizador, password)) {
            System.out.println("-------------   (>^_^)> ACESSO CONCEDIDO!   ------------");
            Menus.adminMenu(); //abre o menu
        } else {
            System.out.println("⌀ --- ⌀ ---- ⌀   Q('.'Q) ACESSO NEGADO! ⌀ ---- ⌀ --- ⌀");
            System.out.println("Ooops! Login ou password incorretos.");
            primaEnter(); //pausa (solicita ENTER para voltar ao menu)
            System.out.println("--------------------------------------------------------");

        }
    }

    /**
     * Função que imprime corretamente valores em euros, sempre com 2 casa decimais
     * e utilizando vírgula.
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
     * Percorre uma matriz e conta quantos elementos são iguais a 1.
     * Numa matriz de lotação: 1 corresponde a um lugar ocupado e 0 corresponde a um lugar livre.
     *
     * @param matriz uma matriz de assentos de uma sala de cinema
     * @return número de lugares ocupados
     */
    public static int contaLugaresOcupados(int[][] matriz) {
        int contador = 0;
        for (int i = 0; i < matriz.length; i++) { //percorre as filas
            for (int j = 0; j < matriz[i].length; j++) { // percorre as os lugares
                if (matriz[i][j] == 1) { //1 = lugar ocupado
                    contador++;
                }
            }
        }
        return contador;
    }

    /**
     * Le o ficheiro GrandeEcra_Filmes.csv e imprime informações de filmes filtrados por género.
     *
     * @param genero genero a ser escolhido pelo utilizador
     * @throws FileNotFoundException se o ficheiro não existir
     */
    public static void buscaFilmeGenero(String genero) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("Ficheiro/GrandeEcra_Filmes.csv"));
        sc.nextLine(); //pula o cabeçalh

        int contador = 0;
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
                System.out.println("--------------------------------------------------------");
            }
        }
        sc.close();

        if (contador == 0) {
            System.out.println("Não foram encontrados filmes do género " + genero + ".");
        } else {
            System.out.println("Foram apresentados " + contador + " filmes do género " + genero);
        }
        primaEnter();
    }

    /**
     * Cria ou substitui o conteúdo de um ficheiro (Ex Sala_Mar.csv), com uma matriz[][]
     *
     * @param caminho localização do ficheiro a ser alterado
     * @param matriz  matriz com a ocupacao dos lugares da sala
     * @throws FileNotFoundException se o ficheiro não existir
     */
    public static void escreveMatrizSala(String caminho, int[][] matriz) throws FileNotFoundException {
        PrintWriter pw = new PrintWriter(caminho); // abre o ficheiro

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) { // corresponde ao lugar/assento
                pw.print(matriz[i][j]);

                if (j < matriz[i].length - 1) {
                    pw.print(";");
                }
            }
            pw.println(); //muda de linha
        }
        pw.close(); //fecha o ficheiro
    }

    /**
     * Le o ficheiro de ocupação de uma sala (Ex:Ficheiro/Sala_Mar.csv) e cria a matriz do ficheiro
     *
     * @param caminho localização do ficheiro da sala
     * @param linhas  filas da sala de cinema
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
     * identifica lugares ocupados através do método contaLugaresOcupados()
     *
     * @throws FileNotFoundException se o ficheiro não existir
     */
    public static void resetSala(String caminho, String sala, int fila, int lugar) throws FileNotFoundException {

        // le o ficheiro da sala
        int[][] matrizAssentos = leMatrizSala(caminho, fila, lugar);

        //conta quantos lugares ocupados existem no ficheiro
        int lugarOcupado = contaLugaresOcupados(matrizAssentos);

        //cabecalho
        System.out.println("<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:");
        System.out.println("--                     ⚠ Atenção!                     --");
        System.out.println("<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:");
        System.out.println("________________________________________________________");
        System.out.println("A sala " + sala + " tem " + lugarOcupado + " lugares ocupados");

        //confirmacao S/N
        System.out.println(" (>^_^)> Tens a certeza de que deseja repor a ocupação? ");
        System.out.println("________________________________________________________");
        System.out.print("S/N ?: ");
        String confirmacao = input.nextLine();
        if (!confirmacao.equalsIgnoreCase("S")) {
            System.out.println("________________________________________________________");
            System.out.println("--            v(-'.'-)v  Operação Anulada.            --");
            System.out.println("-- A Sala " + sala + " não foi alterada.");
            System.out.println("________________________________________________________");
            return;
        }

        // redefine a matriz de ocupação
        for (int i = 0; i < fila; i++) {
            for (int j = 0; j < lugar; j++) {
                matrizAssentos[i][j] = 0; // reescreve tudo para 0
            }
        }

        // rescreve o ficheiro da sala (PrintWritter)
        escreveMatrizSala(caminho, matrizAssentos);

        //mensagem de confirmação
        System.out.println("________________________________________________________");
        System.out.println("--           ^(^.^)^  Operação Concluída.             --");
        System.out.println(lugarOcupado + " lugares libertados.");
        System.out.println("Sala " + sala + ": " + (fila * lugar) + " lugares disponíveis de " + (fila * lugar) + ".");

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
        imprimeEuros("Receita Total: ", receitaTotal);
        imprimeEuros("Valor médio por bilhete: ", mediaBilhetes);
    }

    /**
     * Le o ficheiro GrandeEcra_Bilhetes.csv, calcula e imprime na consola:
     * O total de bilhetes vendidos e a receita total para cada sala.
     * Caso não existam bilhetes para aquela sala, mostra 0.
     * Valores em euro são impressos através do método imprimeEuros().
     *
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
        System.out.println("________________________________________________________");
        System.out.println("Estatísticas de Vendas da Sala " + sala + ": ");
        System.out.println("Vendidos: " + bilhetesSala + " bilhetes");
        imprimeEuros("Receita total: ", receitaSala);
    }

    /**
     * Le o ficheiro GrandeEcra_Bilhetes.csv, calcula e imprime na consola:
     *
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
        System.out.println("________________________________________________________");
        if (bilhetesFilme == 0) { // informa caso nenhuma venda tenha sido feita
            System.out.println("Não existe registo de vendas para este filme");
        } else {
            System.out.println("Estatísticas de Vendas do Filme " + tituloFilme + ": ");
            System.out.println("Vendidos: " + bilhetesFilme + " bilhetes");
            imprimeEuros("Receita total: ", receitaFilme);
        }
    }

    /**
     * Funcao que recebe
     * @param caminho a localização do ficheiro da sala
     * @param sala    nome da sala
     * @param fila    linhas da matriz da sala
     * @param lugar   colunas da matriz da sala
     * @throws FileNotFoundException se o ficheiro não existir
     */
    public static void reservaBilhetes(String caminho, String sala, int fila, int lugar) throws FileNotFoundException {
        System.out.println("--------------------------------------------------------");
        System.out.println("-- SALA " + sala);
        System.out.println();

        // imprime o mapa de assentos antes de reservar
        imprimeMapaAssentos(caminho, fila, lugar);

        // le o ficheiro da sala
        int[][] matrizSala = leMatrizSala(caminho, fila, lugar);

        // calcula os lugares ocupados e livres.
        // se não houver lugares livres, informa ao utilizador e retorna ao menu.
        int lugaresTotal = fila * lugar;
        int lugaresOcupados = contaLugaresOcupados(matrizSala);
        int lugaresLivres = lugaresTotal - lugaresOcupados;
        if (lugaresLivres == 0) {
            System.out.println("Lamentamos, a Sala " + sala + " está cheia.");
            return;
        }

        // solicita ao utilizador a quantidade de bilhetes a reservar,
        // Tem que ser maior que 1 e menor que assentos livres
        int bilhetesQuantidade = leInteiro("Introduza o n.º de bilhetes que deseja reservar: ");
        while (bilhetesQuantidade < 0 || bilhetesQuantidade > lugaresLivres) {
            System.out.println("Ooops! Esta opção não é válida. Tente outra vez!");
            System.out.println("Escolha entre 1 e " + lugaresLivres + " para reservar.");
            System.out.println("Escolha 0 para cancelar.");
            System.out.println("________________________________________________________");
            System.out.println("Quantos bilhetes deseja reservar?");
            bilhetesQuantidade = leInteiro("Introduza um número: ");
        }
        if (bilhetesQuantidade == 0) {
            System.out.println("Reserva cancelada.");
            return;
        }

        String[] letras = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "X", "Z"}; // array com a legenda das filas
        String lugarReservado = "";

        for (int a = 1; a <= bilhetesQuantidade; a++) {
            boolean lugarValido = false; //comeca sempre a falso

            while (!lugarValido) {
                System.out.print("Fila: ");
                String letraFila = input.nextLine().toUpperCase();
                int numLugar = leInteiro("Lugar: ");

                boolean lugarExiste = false; // fica true ate encontrar um lugar

                for (int i = 0; i < fila; i++) { // percorre as filas
                    for (int j = 0; j < lugar; j++) { // percorre os lugares
                        if (letras[i].equals(letraFila) && j == numLugar - 1) { //mesma letra numero
                            lugarExiste = true;
                            if (matrizSala[i][j] == 0) { // se está livre
                                matrizSala[i][j] = 1; // muda para ocupado
                                System.out.println("----------------------");
                                System.out.println("OK! Lugar selecionado!");
                                lugarValido = true; // sai do while, passa ao próximo bilhete
                                lugarReservado = lugarReservado + letraFila + numLugar + " ";
                            } else { // está ocupado
                                System.out.println("Lugar indisponível. Escolha outro lugar.");
                            }
                        }
                    }
                }

                if (!lugarExiste) {
                    System.out.println("Lugar inválido. Escolha outro lugar.");
                }
            }
        }

        // escreve no ficheiro (PrintWritter) para guardar a reserva!
        escreveMatrizSala(caminho, matrizSala);

        //imprime confirmação
        System.out.println("________________________________________________________");
        System.out.println("Reserva confirmada!");
        System.out.println("Foram reservado(s) " + bilhetesQuantidade + " bilhete(s) para a Sala " + sala);
        System.out.println("Lugar(s) Reservado(s): " + lugarReservado);
    }

    /**
     * Solicita e imprime 1)nome, 2)telefone e 3)email ao utilizador.
     */
    public static void novoRegisto() {
        System.out.println("<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:");
        System.out.println("--                    Novo Registo                    --");
        System.out.println("<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:");
        System.out.println(" (>^_^)> Bem vindo!                                   --");
        System.out.println("Por favor, introduza a seguir as suas informações");

        System.out.print("Nome: ");
        String nome = input.nextLine();

        System.out.print("Contacto telefónico: ");
        String contacto = input.nextLine();

        System.out.print("e-mail: ");
        String email = input.nextLine();
        System.out.println("________________________________________________________");
        System.out.println(" <(^.^)> Suas informações foram registadas com sucesso! ");
        System.out.println(" ・ Nome: " + nome);
        System.out.println(" ・ Contacto: " + contacto);
        System.out.println(" ・ e-mail: " + email);
    }

    /**
     * Le um ficheiro de uma sala (Ex:Sala_Mar.csv), imprime um mapa de ocupação dos assentos com legendas.
     * Calcula e imprime 4 fatores: 1) lotação total, 2) número de lugares livres, 3) número de lugares ocupados e
     * 4) taxa de ocupação da sala. Usa o método contaLugaresOcupados() pra calcular lugares ocupados.
     *
     * @param caminho localização do ficheiro da sala
     * @param filas   linhas da matriz da sala
     * @param lugares colunas da matriz da sala
     * @throws FileNotFoundException se o ficheiro não existir
     */
    public static void imprimeMapaAssentos(String caminho, int filas, int lugares) throws FileNotFoundException {
        System.out.println("________________________________________________________");
        System.out.println("------------------------- ECRA -------------------------");
        System.out.println();

        int[][] matrizAssentos = leMatrizSala(caminho, filas, lugares); //cria uma matriz com o ficheiro da sala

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
        System.out.println("________________________________________________________");
        System.out.println("| O | Lugar Livre                | X | Lugar Ocupado");
        System.out.println("________________________________________________________");

        //estatisticas da sala
        int lugaresTotal = filas * lugares;
        int lugaresOcupados = contaLugaresOcupados(matrizAssentos);
        int lugaresLivres = lugaresTotal - lugaresOcupados;
        int taxaOcupacao = lugaresOcupados * 100 / lugaresTotal;

        System.out.println("[ " + lugaresLivres + " ] Livres                        [ " + lugaresOcupados + " ] Ocupados");
        System.out.println("--Taxa de Ocupação Atual: " + taxaOcupacao + " %");
        System.out.println("--Lotação Total da Sala: " + lugaresTotal + " lugares");
        System.out.println("________________________________________________________");

    }

    public static int comparaComAlfabeto(String letra) {
        String []alfabeto = {"a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "x","z"};
        for (int i=0; i< alfabeto.length; i++) {
            if (alfabeto[i].equals(letra)) {
                return i;
            }
        }
        return -1; //apenas quando nao encontra letra
    }


    public static boolean ordemAlfabetica(String a, String b) {
        String[] letrasA = a.toLowerCase().split("");
        String[] letrasB = b.toLowerCase().split("");

        int maisCurto = letrasA.length;
        if (letrasB.length < maisCurto) {
            maisCurto = letrasB.length; //titulo mais curto
        }

        for (int i=0; i < maisCurto; i++) {
            int posA = comparaComAlfabeto(letrasA[i]);
            int posB = comparaComAlfabeto(letrasB[i]);
            if (posA < posB) {
                return true;
            }
            if (posA > posB) {
                return false;
            }
        }
        return letrasA.length < letrasB.length;
    }

    public static void calculaTop3() throws FileNotFoundException {
        // conta quantos filmes existem no ficheiro Filmes.csv
        Scanner sc = new Scanner(new File("Ficheiro/GrandeEcra_Filmes.csv"));
        sc.nextLine(); // salta o cabeçalho
        int totalFilmes = 0;
        while (sc.hasNextLine()) { //calcula quantas linhas o ficheiro tem
            sc.nextLine();
            totalFilmes++;
        }
        sc.close();

        //cria os Arrays com o mesmo tamanho do numero total de filmes
        String[] tituloFilme = new String[totalFilmes];
        int[] bilhetesVendidos = new int[totalFilmes];
        double[] receitaFilme = new double[totalFilmes];

        //GUARDAR OS TITULOS
        sc = new Scanner(new File("Ficheiro/GrandeEcra_Filmes.csv"));
        sc.nextLine(); // salta o cabeçalho

        for (int i = 0; i < totalFilmes; i++) { //guarda o título no array
            String[] titulo = sc.nextLine().split(";");
            tituloFilme[i] = titulo[1];
        }
        sc.close();

        //SOMAR VENDAS
        sc = new Scanner(new File("Ficheiro/GrandeEcra_Bilhetes.csv"));
        sc.nextLine(); // salta o cabeçalho
        while (sc.hasNextLine()) {
            String[] bilhete = sc.nextLine().split(";");
            for (int i = 0; i < totalFilmes; i++) {
                if (tituloFilme[i].equals(bilhete[5])) {
                    bilhetesVendidos[i]++;
                    receitaFilme[i] += Double.parseDouble(bilhete[10]);
                }
            }
        }
        sc.close();

        //IMPRIME TOP3
        System.out.println("-- TOP 3 Filmes de Maior Receita!                     --");
        System.out.println("--------------------------------------------------------");
        //i=posicao (primeiro, segundo ou terceiro lugar)
        for (int i = 1; i <= 3; i++) { //ciclo de 1 a 3 na posicao do top3
            int primeiroLugar = -1; // posição neutra. Explicação: o ranking vai de 0 a totalFilmes, por isso "-1" define uma posicao limpa/neutra/vazia.
            for (int j = 0; j < totalFilmes; j++) { // passa por toda a lista de filmes
                if (bilhetesVendidos[j] > 0) { //aceita apenas filmes com bilhetes vendidos
                    if (primeiroLugar == -1 || receitaFilme[j] > receitaFilme[primeiroLugar]) {
                        primeiroLugar = j;
                    } else if (receitaFilme[j] == receitaFilme[primeiroLugar]
                            && ordemAlfabetica(tituloFilme[j], tituloFilme[primeiroLugar])) {
                        primeiroLugar = j;  // em caso de empate, fica o que vem primeiro no alfabeto
                    }
                }
            }
            if (primeiroLugar == -1) { //quando não houver filme com venda: break
                break;
            }

            imprimeEuros(i + ". " + tituloFilme[primeiroLugar] + " | " + bilhetesVendidos[primeiroLugar] + " bilhetes | ", receitaFilme[primeiroLugar]);
            bilhetesVendidos[primeiroLugar] = 0; // remove o primeiro lugar da rodada
        }
    }

    public static void recomendaFilme() throws FileNotFoundException {
        //nao mostra filme se idade < idade minima do filme
        //30pontos se genero
        //20pontos se duracao <= tempo disponivel
        //10pontos se anoFilme >= ano que utilizador informou
        //20pontos se classificacao >=8
        //10pontos se classificacao >=9

        System.out.println("________________________________________________________");
        System.out.println("--      Temos as melhores recomendações para si!      --");
        System.out.println("--        Precisamos de mais algumas informações      --");
        System.out.println("Por favor, introduza a seguir...");
        int idadeInformada = leInteiro("Idade: ");
        System.out.print("Género: ");
        String generoPreferido = input.nextLine();
        int tempoDisponivel = leInteiro("Tempo disponível (em minutos) para assistir: ");
        int anoMinimo = leInteiro("Ano mínimo de lançamento do filme: ");


        // conta quantos filmes existem no ficheiro Filmes.csv
        Scanner sc = new Scanner(new File("Ficheiro/GrandeEcra_Filmes.csv"));
        sc.nextLine(); // salta o cabeçalho
        int totalFilmes = 0;
        while (sc.hasNextLine()) { //calcula quantas linhas o ficheiro tem
            sc.nextLine();
            totalFilmes++;
        }
        sc.close();

        //cria os Arrays com o mesmo tamanho do numero total de filmes
        String[] titulo = new String[totalFilmes];
        String[] genero = new String[totalFilmes]; //indice 2
        int[] duracao = new int[totalFilmes]; //indice 5
        double[] classificacao = new double[totalFilmes]; //indice 7
        int[] pontos = new int[totalFilmes];

        sc = new Scanner(new File("Ficheiro/GrandeEcra_Filmes.csv"));
        sc.nextLine(); // salta o cabeçalho

        for (int i = 0; i < totalFilmes; i++) {
            String[] filme = sc.nextLine().split(";");

            //guarda no array
            titulo[i] = filme[1];
            genero[i] = filme[2];
            duracao[i] = Integer.parseInt(filme[5]);
            classificacao[i] = Double.parseDouble(filme[7]);

            //le (nao precisa guardar em array)
            int anoFilme = Integer.parseInt(filme[4]);
            int idadeMinima = Integer.parseInt(filme[6]);

            //PONTOS
            if (idadeInformada < idadeMinima) { //exclui se idade < idade minima do filme
                pontos[i] = -1;
            } else { // adiciona pontos
                if (genero[i].equalsIgnoreCase(generoPreferido)) {
                    pontos[i] += 30;
                }
                if (duracao[i] <= tempoDisponivel) {
                    pontos[i] += 20;
                }
                if (anoFilme >= anoMinimo) {
                    pontos[i] += 10;
                }
                if (classificacao[i] >= 8) {
                    pontos[i] += 20;
                }
                if (classificacao[i] >= 9) {
                    pontos[i] += 10;
                }
            }
        }
        sc.close(); //guarda e fecha o ficheiro

        //Top 3 recomendacoes
        System.out.println("____________________________________________________________");
        System.out.println("posição | título | género | duração | classificação | pontos");
        for (int posicao = 1; posicao <= 3; posicao++) { //ciclo de 1 a 3 na posicao do top3. i=posicao no ranking
            int primeiroLugar = -1; // posição neutra. Explicação: o ranking vai de 0 a totalFilmes, por isso "-1" define uma posicao limpa/neutra/vazia.

            for (int j = 0; j < totalFilmes; j++) { // passa por toda a lista de filmes
                if (pontos[j] >= 0) { // só filmes não excluídos
                    if (primeiroLugar == -1 || pontos[j] > pontos[primeiroLugar]) {
                        primeiroLugar = j; // tem mais pontos
                    } else if (pontos[j] == pontos[primeiroLugar] && classificacao[j] > classificacao[primeiroLugar]) {
                        primeiroLugar = j; // empate: maior classificação
                    }
                }
            }

            //quando não houver recomendações
            if (primeiroLugar == -1) { //quando a melhor posicao no raking nao for mais neutra
                if (posicao == 1) { // se for 1, entao nao ha nenhum filme
                    System.out.println("Lamentamos, não temos recomendações para si.");
                    System.out.println("________________________________________________________");
                }
                break;
            }

            //imprime TOP3 recomendacoes
            System.out.println(posicao + "º lugar: " + titulo[primeiroLugar] + " | " + genero[primeiroLugar] + " | " + duracao[primeiroLugar] + " min | " + classificacao[primeiroLugar] + " | " + pontos[primeiroLugar] + " pontos");
            pontos[primeiroLugar]= -1; //remove o primeiro lugar do ciclo
        }
    }


    public static void quizCinematografico(int numPerguntas, String modalidade) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("Ficheiro/GrandeEcra_Quiz.csv"));
        sc.nextLine(); // salta o cabeçalho
        //conta o total de questoes no ficheiro
        int totalPerguntas = 0;
        while (sc.hasNextLine()) {
            sc.nextLine();
            totalPerguntas++;
        }
        sc.close();

        // define o array de questoes
        String[][] quiz = new String[totalPerguntas][6];
        sc = new Scanner(new File("Ficheiro/GrandeEcra_Quiz.csv"));
        sc.nextLine(); // salta o cabeçalho

        for (int i = 0; i < totalPerguntas; i++) {
            String[] linha = sc.nextLine().split(";");
            for (int j = 0; j < 6; j++) {
                quiz[i][j] = linha[j];
            }
        }
        sc.close();

        //sorteio random
        Random aleatorio = new Random();
        boolean[] jaSaiu = new boolean[totalPerguntas]; // para não repetir perguntas
        int certas = 0;


        System.out.println("Quiz cabecelho");

        for (int i = 0; i < numPerguntas; i++) {
            // sorteia uma questao, sem repetir
            int sorteada = aleatorio.nextInt(totalPerguntas);
            while (jaSaiu[sorteada]) {
                sorteada = aleatorio.nextInt(totalPerguntas);
            }
            jaSaiu[sorteada] = true;

            // imprime a questao
            System.out.println("Pergunta " + (i + 1) + " de " + numPerguntas);
            System.out.println(quiz[sorteada][0]);
            for (int k = 1; k <= 4; k++) {
                System.out.println(k + ". " + quiz[sorteada][k]);
            }

            //avalia a resposta
            int resposta = leInteiro("-<<>> Introduza a resposta: ");
            while (resposta < 1 || resposta > 4) {
                System.out.println("Ooops! Escolha uma resposta entre 1 e 4.");
                resposta = leInteiro("-<<>> Introduza a resposta: ");
            }

            int certa = Integer.parseInt(quiz[sorteada][5]);
            if (certa == resposta) {
                System.out.println("Resposta correta!");
                certas++;
            } else {
                System.out.println("Resposta incorreta!");
                System.out.println("A resposta correta é: " + certa + ".");
                System.out.println(quiz[sorteada][certa]);
                System.out.println("--------------------------------------------------------");
            }
        }

        //classificacao final
        int erradas = numPerguntas - certas;
        int percentagem = certas * 100 / numPerguntas;

        String classificacao;
        if (percentagem < 25) {
            classificacao = "Só veio pelas pipocas";
        } else if (percentagem < 50) {
            classificacao = "Só vê ao domingo à tarde";
        } else if (percentagem < 75) {
            classificacao = "Cinéfilo de bancada";
        } else if (percentagem < 100) {
            classificacao = "Spielberg da freguesia";
        } else {
            classificacao = "Óscar de Ouro";
        }

        System.out.println("--------------------------------------------------------");
        System.out.println("Respostas certas: " + certas);
        System.out.println("Respostas erradas: " + erradas);
        System.out.println("Percentagem de sucesso: "+ percentagem);
        System.out.println("Classificação: " + classificacao);
    }
}





