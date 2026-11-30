package cinema;
import java.io.FileNotFoundException;
import static cinema.Biblioteca.*;
import static cinema.Biblioteca.quizCinematografico;

public class Menus {

    /**
     * Menu Principal do programa que apresenta 2 opções ao utilizador.
     * Repete até que o utilizador escolha 0 para encerrar o programa.
     * @throws FileNotFoundException se o ficheiro não existir.
     */
    public static void mainMenu() throws FileNotFoundException {
        int opcaoUtilizador;
        do {
            System.out.println("<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:");
            System.out.println("<<>><<>><<>><<>><<>><<>><<>><<>><<>><<>><<>><<>><<>><<>>");
            System.out.println("xxx               G R A N D E   E C R A              xxx");
            System.out.println("<<>><<>><<>><<>><<>><<>><<>><<>><<>><<>><<>><<>><<>><<>>");
            System.out.println("-<<>>------- Bem vindo ao Cinema Grande Ecrã! ------<<>>");
            System.out.println("                       \\\\ (^_^) //                     ");
            System.out.println("--------------------------------------------------------");
            System.out.println(" (>^_^)> Por favor, identifique-se!                   --");
            System.out.println("--------------------------------------------------------");
            System.out.println("[1] Equipa da Administração");
            System.out.println("[2] Cliente");
            System.out.println("________________________________________________________");
            System.out.println("[0] Encerrar");
            System.out.println("--------------------------------------------------------");
            opcaoUtilizador = leInteiro("-<<>> Introduza uma opção válida: ");
            System.out.println("--------------------------------------------------------");

            switch (opcaoUtilizador) {
                case 0: // encerra o programa
                    leFicheiroImprimeNaConsola("Ficheiro/GrandeEcra_Copyright.txt");
                    break;
                case 1: // menu da equipa de administração
                    solicitaAutenticacao();
                    break;
                case 2: // menu do cliente
                    clienteMenu();
                    break;
                default:
                    mensagemMenuDefault();
                    primaEnter(); //pausa (solicita ENTER para continuar)
            }
        } while (opcaoUtilizador!= 0);
    }

    /**
     * Menu da Equipa de Administração,
     * Protegido com login e palavra-passe através dos métodos solicitaAutenticacao() e validaLoginPassword().
     * Apresenta 6 opções. Utiliza o método leInteiro() para solicitar uma opção válida ao utilizador.
     * Repete até que o utilizador escolha 0, que retorna ao Menu Principal.
     * @throws FileNotFoundException se o ficheiro não existir
     */
    public static void adminMenu() throws FileNotFoundException {
        int opcaoUtilizador;
        do {
            System.out.println("<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:");
            System.out.println("<<>><<>><<>><<>><<>><<>><<>><<>><<>><<>><<>><<>><<>><<>>");
            System.out.println("xxx              A D M I N I S T R A C Ã O           xxx");
            System.out.println("<<>><<>><<>><<>><<>><<>><<>><<>><<>><<>><<>><<>><<>><<>>");
            System.out.println("--    Bem Vindo ao Menu da Equipa de Administração!   --");
            System.out.println("________________________________________________________");
            System.out.println(" (>'')> O que deseja fazer?                           --");
            System.out.println("--------------------------------------------------------");
            System.out.println("[1] Consultar Ficheiros"); //feito
            System.out.println("[2] Consultar Estatísticas Gerais de Vendas"); //feito
            System.out.println("[3] Consultar Receita por Sala"); //feito
            System.out.println("[4] Consultar Receita por Filme"); //feito
            System.out.println("[5] Ver Top 3 Filmes de maior receita"); //feito
            System.out.println("[6] Fazer reset da lotação de uma sala"); //feito
            System.out.println("________________________________________________________");
            System.out.println("[0] Retornar ao Menu Principal");
            System.out.println("--------------------------------------------------------");
            System.out.println("<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:");
            opcaoUtilizador = leInteiro("-<<>> Introduza uma opção válida: ");
            System.out.println("--------------------------------------------------------");

            switch (opcaoUtilizador) {
                case 0:
                    System.out.println("Escolheu Retornar");
                    encerraMenu();
                    break;
                case 1:
                    consultaFicheirosMenu(); //submenu
                    break;
                case 2:
                    estatisticasGeraisDeVendas();
                    primaEnter();
                    break;
                case 3:
                    consultaSalaReceitaMenu(); //submenu
                    break;
                case 4: //utilizar equalsIgnoreCase
                    consultaFilmeMenu(); //submenu
                    break;
                case 5:
                    calculaTop3();
                    primaEnter();
                    break;
                case 6:
                    consultaSalaResetMenu(); //submenu
                    break;
                default:
                    mensagemMenuDefault();
                    primaEnter();
            }
        } while (opcaoUtilizador!= 0);
    }

    /**
     * Menu do Cliente, que apresenta 7 opções ao utilizador.
     * Repete até que o utilizador escolha 0, que retorna ao Menu Principal.
     * @throws FileNotFoundException se o ficheiro não existir
     */
    public static void clienteMenu() throws FileNotFoundException {
        int opcaoUtilizador;
        do {
            System.out.println("<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:");
            System.out.println("<<>><<>><<>><<>><<>><<>><<>><<>><<>><<>><<>><<>><<>><<>>");
            System.out.println("xxx                   C L I E N T E                  xxx");
            System.out.println("<<>><<>><<>><<>><<>><<>><<>><<>><<>><<>><<>><<>><<>><<>>");
            System.out.println("--  Bem Vindo ao Menu do Cliente Cinema Grande Ecrã!  --");
            System.out.println("________________________________________________________");
            System.out.println(" (>'')> O que deseja fazer?                           --");
            System.out.println("--------------------------------------------------------");
            System.out.println("[1] Criar uma Nova Conta"); //feito
            System.out.println("[2] Consultar Cartaz Cinematográfico"); //feito
            System.out.println("[3] Buscar Filmes por Género"); //feito
            System.out.println("[4] Visualizar Mapa de Assentos de uma sala"); //feito
            System.out.println("[5] Reservar Bilhetes"); //feito
            System.out.println("[6] Receber Recomendação de Filmes"); //feito
            System.out.println("[7] Participar de um Quiz Cinematográfico"); // feito
            System.out.println("________________________________________________________");
            System.out.println("[0] Retornar ao Menu Principal");
            System.out.println("--------------------------------------------------------");
            System.out.println("<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:");
            opcaoUtilizador = leInteiro("-<<>> Introduza uma opção válida: ");
            System.out.println("--------------------------------------------------------");

            switch (opcaoUtilizador) {
                case 0:
                    System.out.println("Escolheu Retornar");
                    encerraMenu(); //volta ao menu principal
                    break;
                case 1:
                    novoRegisto();
                    primaEnter(); // pausa (solicita ENTER para continuar)
                    break;
                case 2:
                    leFicheiroImprimeNaConsola("Ficheiro/GrandeEcra_Cartaz.txt");
                    primaEnter();
                    break;
                case 3:
                    consultaGeneroMenu(); //submenu
                    break;
                case 4:
                    consultaMapaAssentosMenu(); //submenu
                    break;
                case 5:
                    consultaSalaReservaMenu(); //submenu
                    break;
                case 6:
                    recomendaFilme();
                    primaEnter();
                    break;
                case 7:
                    quizMenu();
                    primaEnter();
                    break;
                default:
                    mensagemMenuDefault();
                    primaEnter();
            }
        } while (opcaoUtilizador!= 0);
    }

    /**
     * Submenu do Menu da Equipa de Administração (ligado à opção 1),
     * que solicita um ficheiro para ser impresso
     * Repete até que utilizador introduza 0.
     * @throws FileNotFoundException se o ficheiro não existir
     */
    public static void consultaFicheirosMenu() throws FileNotFoundException {
        int opcaoFicheiro;
        do {
            System.out.println("<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:");
            System.out.println("--                Consultar Ficheiros                 --");
            System.out.println("<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:");
            System.out.println("________________________________________________________");
            System.out.println(" (>'')> Que Ficheiro deseja consultar?                --");
            System.out.println("--------------------------------------------------------");
            System.out.println("[1] GrandeEcra_AdminLogin.csv");
            System.out.println("[2] GrandeEcra_Bilhetes.csv");
            System.out.println("[3] GrandeEcra_Cartaz.txt");
            System.out.println("[4] GrandeEcra_Copyright.txt");
            System.out.println("[5] GrandeEcra_Filmes.csv");
            System.out.println("[6] GrandeEcra_Quiz.csv");
            System.out.println("[7] Sala_Mar.csv");
            System.out.println("[8] Sala_Sol.csv");
            System.out.println("[9] Sala_Terra.csv");
            System.out.println("________________________________________________________");
            System.out.println("[0] Retornar ao Menu da Equipa de Administração!");
            System.out.println("--------------------------------------------------------");
            opcaoFicheiro = leInteiro("-<<>> Introduza uma opção válida: ");
            System.out.println("--------------------------------------------------------");

            if (opcaoFicheiro !=0) { // cabecalho do ficheiro
                System.out.println("xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx");
                System.out.println("                    Início do Ficheiro                  ");
                System.out.println("________________________________________________________");
            }

            switch (opcaoFicheiro) {
                case 0:
                    System.out.println("Escolheu Retornar");
                    encerraMenu();
                    break;
                case 1: //login
                    leFicheiroImprimeNaConsola("Ficheiro/GrandeEcra_AdminLogin.csv");
                    break;
                case 2: //bilhetes
                    leFicheiroImprimeNaConsola("Ficheiro/GrandeEcra_Bilhetes.csv");
                    break;
                case 3: //cartaz
                    leFicheiroImprimeNaConsola("Ficheiro/GrandeEcra_Cartaz.txt");
                    break;
                case 4: //copyright
                    leFicheiroImprimeNaConsola("Ficheiro/GrandeEcra_Copyright.txt");
                    break;
                case 5: //filmes
                    leFicheiroImprimeNaConsola("Ficheiro/GrandeEcra_Filmes.csv");
                    break;
                case 6: //quiz
                    leFicheiroImprimeNaConsola("Ficheiro/GrandeEcra_Quiz.csv");
                    break;
                case 7: //salaMar
                    leFicheiroImprimeNaConsola("Ficheiro/Sala_Mar.csv");
                    break;
                case 8: //salaSol
                    leFicheiroImprimeNaConsola("Ficheiro/Sala_Sol.csv");
                    break;
                case 9: //salaTerra
                    leFicheiroImprimeNaConsola("Ficheiro/Sala_Terra.csv");
                    break;
                default:
                    mensagemMenuDefault();

            }
            if (opcaoFicheiro >= 1 && opcaoFicheiro <= 9) { // imprime rodapé, se a opcao foi valida
                System.out.println("xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx");
                System.out.println("                     Fim do Ficheiro                    ");
                primaEnter();
            }

        } while (opcaoFicheiro != 0);
    }

    /**
     * Submenu do Menu da Equipa de Administração (ligado à opção 3),
     * que solicita uma sala para imprimir a receita.
     * Repete até que utilizador introduza 0.
     *
     * @throws FileNotFoundException se o ficheiro não existir
     */
    public static void consultaSalaReceitaMenu() throws FileNotFoundException {
        int opcaoSala;
        do {
            System.out.println("<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:");
            System.out.println("--            Consultar Receita de uma Sala           --");
            System.out.println("<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:");
            System.out.println("________________________________________________________");
            System.out.println(" (>'')> Que Sala deseja consultar?                    --");
            System.out.println("--------------------------------------------------------");
            System.out.println("[1] Sala Mar");
            System.out.println("[2] Sala Sol");
            System.out.println("[3] Sala Terra");
            System.out.println("________________________________________________________");
            System.out.println("[0] Retornar ao Menu da Equipa de Administração!");
            System.out.println("--------------------------------------------------------");
            opcaoSala = leInteiro("-<<>> Introduza uma opção válida: ");
            System.out.println("--------------------------------------------------------");

            switch (opcaoSala) {
                case 0:
                    System.out.println("Escolheu Retornar");
                    encerraMenu(); //volta ao menu da administração
                    break;
                case 1:
                    receitaSala("Mar");
                    primaEnter(); //pausa (solicita ENTER para continuar)
                    break;
                case 2:
                    receitaSala("Sol");
                    primaEnter(); //pausa (solicita ENTER para continuar)
                    break;
                case 3:
                    receitaSala("Terra");
                    primaEnter(); //pausa (solicita ENTER para continuar)
                    break;
                default:
                    mensagemMenuDefault();
                    primaEnter(); //pausa (solicita ENTER para continuar)
            }
        } while (opcaoSala != 0);
    }

    /**
     * Submenu do Menu da Equipa de Administração (ligado à opção 4),
     * que solicita o nome de um filme e imprime a receita gerada pelo filme.
     * @throws FileNotFoundException se o ficheiro não existir
     */
    public static void consultaFilmeMenu() throws FileNotFoundException {
        String tituloFilme;
        int opcaoFilme;
        do {
            System.out.println("<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:");
            System.out.println("--           Consultar a Receita de um Filme          --");
            System.out.println("<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:");
            System.out.println("________________________________________________________");
            System.out.println(" (>'')> Escolha uma opção:                            --");
            System.out.println("--------------------------------------------------------");
            System.out.println("[1] Introduzir o nome de filme");
            System.out.println("________________________________________________________");
            System.out.println("[0] Retornar ao Menu da Equipa de Administração!");
            System.out.println("--------------------------------------------------------");
            opcaoFilme = leInteiro("-<<>> Introduza uma opção válida: ");
            System.out.println("--------------------------------------------------------");

            switch (opcaoFilme) {
                case 0:
                    System.out.println("Escolheu Retornar");
                    encerraMenu(); //volta ao menu da administração
                    break;
                case 1:
                    System.out.println("________________________________________________________");
                    System.out.println("Por favor,");
                    System.out.println("-<<>> Introduza o título do filme: ");
                    tituloFilme = input.nextLine();

                    receitaFilme(tituloFilme);

                    primaEnter(); //pausa (solicita ENTER para continuar)
                    break;
                default:
                    mensagemMenuDefault();
                    primaEnter(); //pausa (solicita ENTER para continuar)
            }
        } while (opcaoFilme != 0); // repete o menu enquanto não optar por 0
    }

    /**
     * Submenu do Menu da Equipa de Administração (ligado à opção 6),
     * que solicita uma sala para resetar a sua ocupação.
     * @throws FileNotFoundException se o ficheiro não existir
     */
    public static void consultaSalaResetMenu() throws FileNotFoundException {
        int opcaoSala;
        do {
            System.out.println("<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:");
            System.out.println("--             Reset da Ocupação de Salas             --");
            System.out.println("<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:");
            System.out.println("________________________________________________________");
            System.out.println(" (>'')> Para qual Sala deseja fazer reset à ocupação? --");
            System.out.println("--------------------------------------------------------");
            System.out.println("[1] Sala Mar");
            System.out.println("[2] Sala Sol");
            System.out.println("[3] Sala Terra");
            System.out.println("________________________________________________________");
            System.out.println("[0] Retornar ao Menu da Equipa de Administração!");
            System.out.println("--------------------------------------------------------");
            opcaoSala = leInteiro("-<<>> Introduza uma opção válida: ");
            System.out.println("--------------------------------------------------------");
            switch (opcaoSala) {
                case 0:
                    System.out.println("Escolheu Retornar");
                    encerraMenu(); //volta ao menu da administração
                    break;
                case 1:
                    resetSala("Ficheiro/Sala_Mar_teste.csv", "Mar", 6, 8);
                    primaEnter(); //pausa (solicita ENTER para continuar)
                    break;
                case 2:
                    resetSala("Ficheiro/Sala_Sol_teste.csv", "Sol", 12, 16);
                    primaEnter();
                    break;
                case 3:
                    resetSala("Ficheiro/Sala_Terra_teste.csv", "Terra", 10, 12);
                    primaEnter();
                    break;
                default:
                    mensagemMenuDefault();
                    primaEnter();
            }
        } while (opcaoSala != 0);
    }

    /**
     * Submenu do Menu de Clientes (ligado à opção 3), que solicita um género
     * a ser pesquisado.
     * Repete até o utilizador introduzir "0" ou "sair"
     * @throws FileNotFoundException se o ficheiro de buscaFilmeGenero() não existir
     */
    public static void consultaGeneroMenu() throws FileNotFoundException {
        String opcaoGenero;
        do {
            System.out.println("<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:");
            System.out.println("--              Buscar Filmes por Género              --");
            System.out.println("<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:");
            System.out.println("________________________________________________________");
            System.out.println(" (>'')> Que Género deseja consultar?                  --");
            System.out.println("--------------------------------------------------------");
            System.out.println("Ação");
            System.out.println("Animação");
            System.out.println("Aventura");
            System.out.println("Comédia");
            System.out.println("Drama");
            System.out.println("Fantasia");
            System.out.println("Ficção Científica");
            System.out.println("Romance");
            System.out.println("Terror");
            System.out.println("________________________________________________________");
            System.out.println("[0] Retornar ao Menu do Cliente!");
            System.out.println("--------------------------------------------------------");
            System.out.print("-<<>> Introduza o género: ");
            opcaoGenero = input.nextLine().toLowerCase();
            System.out.println("--------------------------------------------------------");

            switch (opcaoGenero) {
                case "0":
                case "sair":
                    System.out.println("Escolheu Retornar");
                    encerraMenu();
                    break;
                case "acao":
                case "ação":
                case "acão":
                case "açao":
                    buscaFilmeGenero("Acao");
                    break;
                case "animacao":
                case "animação":
                case "animacão":
                case "animaçao":
                    buscaFilmeGenero("Animacao");
                    break;
                case "aventura":
                    buscaFilmeGenero("Aventura");
                    break;
                case "comedia":
                case "comédia":
                    buscaFilmeGenero("Comedia");
                    break;
                case "drama":
                    buscaFilmeGenero("Drama");
                    break;
                case "fantasia":
                    buscaFilmeGenero("Fantasia");
                    break;
                case "ficcao cientifica":
                case "ficção cientifica":
                case "ficcão cientifica":
                case "ficçao cientifica":
                case "ficcao cientifíca":
                case "ficção cientifíca":
                case "ficcão cientifíca":
                case "ficçao cientifíca":
                    buscaFilmeGenero("Ficcao Cientifica");
                    break;
                case "romance":
                    buscaFilmeGenero("Romance");
                    break;
                case "terror":
                    buscaFilmeGenero("Terror");
                    break;
                default:
                    mensagemMenuDefault();
            }
        } while (!opcaoGenero.equals("0") && !opcaoGenero.equals("sair"));
    }

    /**
     * Submenu do Menu de Clientes (ligado à opção 4), que solicita uma sala
     * para imprimir o mapa de assentos e as estatísticas de lotação.
     * Repete até o utilizador introduzir "0".
     * @throws FileNotFoundException se o ficheiro não existir
     */
    public static void consultaMapaAssentosMenu() throws FileNotFoundException {
        int opcaoSala;
        do {
            System.out.println("<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:");
            System.out.println("--                   Consultar Lugares                --");
            System.out.println("<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:");
            System.out.println("________________________________________________________");
            System.out.println(" (>'')> Que Sala deseja consultar?                    --");
            System.out.println("--------------------------------------------------------");
            System.out.println("[1] Sala Mar");
            System.out.println("[2] Sala Sol");
            System.out.println("[3] Sala Terra");
            System.out.println("________________________________________________________");
            System.out.println("[0] Retornar ao Menu de Clientes!");
            System.out.println("--------------------------------------------------------");
            opcaoSala = leInteiro("-<<>> Introduza uma opção válida: ");
            System.out.println("--------------------------------------------------------");

            switch (opcaoSala) {
                case 0:
                    System.out.println("Escolheu Retornar");
                    encerraMenu(); //volta ao menu de clientes
                    break;
                case 1:
                    System.out.println("________________________________________________________");
                    System.out.println("----------------------- SALA MAR -----------------------");
                    imprimeMapaAssentos("Ficheiro/Sala_Mar_teste.csv", 6,8);
                    primaEnter(); //pausa (solicita ENTER para continuar)
                    break;
                case 2:
                    System.out.println("________________________________________________________");
                    System.out.println("----------------------- SALA SOL -----------------------");
                    imprimeMapaAssentos("Ficheiro/Sala_Sol_teste.csv", 12, 16);
                    primaEnter(); //pausa (solicita ENTER para continuar)
                    break;
                case 3:
                    System.out.println("________________________________________________________");
                    System.out.println("----------------------- SALA TERRA ---------------------");
                    imprimeMapaAssentos("Ficheiro/Sala_Terra_teste.csv", 10, 12);
                    primaEnter(); //pausa (solicita ENTER para continuar)
                    break;
                default:
                    mensagemMenuDefault();
                    primaEnter(); //pausa (solicita ENTER para continuar)
            }
        } while (opcaoSala != 0);
    }

    /**
     * Submenu do Menu de Clientes (ligado à opção 5),
     * que solicita uma sala para reservar bilhetes.
     * Repete até o utilizador introduzir "0".
     * @throws FileNotFoundException se o ficheiro não existir
     */
    public static void consultaSalaReservaMenu() throws FileNotFoundException {
        int opcaoSala;
        do {
            System.out.println("<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:");
            System.out.println("--                  Reservar Bilhetes                 --");
            System.out.println("<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:");
            System.out.println("________________________________________________________");
            System.out.println(" (>'')> Em que Sala deseja reservar um bilhete?       --");
            System.out.println("--------------------------------------------------------");
            System.out.println("[1] Sala Mar");
            System.out.println("[2] Sala Sol");
            System.out.println("[3] Sala Terra");
            System.out.println("________________________________________________________");
            System.out.println("[0] Retornar ao Menu de Clientes!");
            System.out.println("--------------------------------------------------------");
            opcaoSala = leInteiro("-<<>> Introduza uma opção válida: ");
            System.out.println("--------------------------------------------------------");
            switch (opcaoSala) {
                case 0:
                    System.out.println("Escolheu Retornar");
                    encerraMenu();
                    break;
                case 1:
                    reservaBilhetes("Ficheiro/Sala_Mar_teste.csv", "Mar", 6, 8);
                    primaEnter();
                    break;
                case 2:
                    reservaBilhetes("Ficheiro/Sala_Sol_teste.csv", "Sol", 12, 16);
                    primaEnter();
                    break;
                case 3:
                    reservaBilhetes("Ficheiro/Sala_Terra_teste.csv", "Terra", 10, 12);
                    primaEnter();
                    break;
                default:
                    mensagemMenuDefault();
                    primaEnter();
            }
        } while (opcaoSala != 0);
    }

    public static void quizMenu() throws FileNotFoundException {
        int opcaoSala;
        do {
            System.out.println("<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:");
            System.out.println("--                Quiz Cinematográfico                --");
            System.out.println("<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:<:>:");
            System.out.println("________________________________________________________");
            System.out.println(" (>'')> Escolha o quiz!                               --");
            System.out.println("--------------------------------------------------------");
            System.out.println("[1] Curta-Metragem (5 perguntas)");
            System.out.println("[2] Longa-Metragem (10 perguntas)");
            System.out.println("[3] Saga Completa (20 perguntas)");
            System.out.println("________________________________________________________");
            System.out.println("[0] Retornar ao Menu de Clientes!");
            System.out.println("--------------------------------------------------------");
            opcaoSala = leInteiro("-<<>> Introduza uma opção válida: ");
            System.out.println("--------------------------------------------------------");
            switch (opcaoSala) {
                case 0:
                    System.out.println("Escolheu Retornar");
                    encerraMenu();
                    break;
                case 1:
                    quizCinematografico(5,"CURTA-METRAGEM");
                    primaEnter();
                    break;
                case 2:
                    quizCinematografico(10,"LONGA-METRAGEM");
                    primaEnter();
                    break;
                case 3:
                    quizCinematografico(20,"SAGA-COMPLETA");
                    primaEnter();
                    break;
                default:
                    mensagemMenuDefault();
                    primaEnter();
            }
        } while (opcaoSala != 0);
    }

}