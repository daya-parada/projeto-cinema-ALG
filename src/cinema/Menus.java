package cinema;
import java.io.FileNotFoundException;

public class Menus {

    /**
     * Menu Principal do programa que apresenta 2 opções:
     * Acessar o Menu da Equipa de Administração e/ou acessar o Menu de Clientes.
     * Utiliza o método leInteiro() para solicitar uma opção válida ao utilizador.
     * Utiliza o método solicitaAutenticacao() para proteger o Menu da Equipa de
     * Administração com login e senha.
     * Repete até que o utilizador escolha 0, para encerrar o programa.
     * @throws FileNotFoundException se o ficheiro não existir.
     */
    public static void mainMenu() throws FileNotFoundException {
        int opcaoUtilizador;
        do {
            System.out.println("xxx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xxx");
            System.out.println("xxx                  Grande Ecrã                 xxx");
            System.out.println("xxx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xxx");
            System.out.println("-Bem vindo ao Menu Principal do Cinema Grande Ecrã!-");
            System.out.println("----------------------------------------------------");
            System.out.println("-- Por favor, identifique-se!                     --");
            System.out.println("----------------------------------------------------");
            System.out.println("[1] Equipa da Administração");
            System.out.println("[2] Cliente");
            System.out.println("____________________________________________________");
            System.out.println("[0] Encerrar");
            System.out.println("----------------------------------------------------");
            opcaoUtilizador = Biblioteca.leInteiro("-- Introduza uma opção válida: ");
            System.out.println("----------------------------------------------------");

            switch (opcaoUtilizador) {
                case 0: // encerra o programa
                    System.out.println("xxx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xxx");
                    System.out.println("xxx                                              xxx");
                    System.out.println("xxx                  VOLTE SEMPRE!               xxx");
                    System.out.println("xxx                                              xxx");
                    System.out.println("xxx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xxx");
                    break;
                case 1: // menu da equipa de administração
                    Biblioteca.solicitaAutenticacao();
                    break;
                case 2: // menu do cliente
                    Menus.clienteMenu();
                    break;
                default:
                    Biblioteca.mensagemMenuDefault();
                    Biblioteca.primaEnter(); //pausa (solicita ENTER para continuar)
            }
        } while (opcaoUtilizador!= 0);
    }

    /**
     * Menu da Equipa de Administração,
     * Protegido com login e palavra-passe através dos métodos solicitaAutenticacao() e validaLogin().
     * Apresenta 6 opções. Utiliza o método leInteiro() para solicitar uma opção válida ao utilizador.
     * Repete até que o utilizador escolha 0, que retorna ao Menu Principal.
     * @throws FileNotFoundException se o ficheiro não existir
     */
    public static void adminMenu() throws FileNotFoundException {
        int opcaoUtilizador;
        do {
            System.out.println("xxx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xxx");
            System.out.println("xxx                 Administração                xxx");
            System.out.println("xxx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xxx");
            System.out.println("--- Bem Vindo ao Menu da Equipa de Administração!---");
            System.out.println("----------------------------------------------------");
            System.out.println("-- O que deseja fazer?                            --");
            System.out.println("----------------------------------------------------");
            System.out.println("[1] Consultar Ficheiros"); //feito
            System.out.println("[2] Consultar Estatísticas Gerais de Vendas"); //feito
            System.out.println("[3] Consultar Receita por Sala"); //feito
            System.out.println("[4] Consultar Receita por Filme"); //feito
            System.out.println("[5] Ver Top 3 Filmes de maior receita"); // EM CONSTRUCAO
            System.out.println("[6] Fazer reset da lotação de uma sala"); // EM CONSTRUCAO
            System.out.println("____________________________________________________");
            System.out.println("[0] Retornar ao Menu Principal");
            System.out.println("----------------------------------------------------");
            opcaoUtilizador = Biblioteca.leInteiro("-- Introduza uma opção válida: ");
            System.out.println("----------------------------------------------------");

            switch (opcaoUtilizador) {
                case 0:
                    System.out.println("Escolheu Retornar");
                    Biblioteca.encerraMenu();
                    break;
                case 1:
                    Biblioteca.consultaFicheiros();
                    break;
                case 2:
                    Biblioteca.estatisticasGeraisDeVendas();
                    Biblioteca.primaEnter();
                    break;
                case 3:
                    Biblioteca.consultaSala();
                    Biblioteca.primaEnter();
                    break;
                case 4: //utilizar equalsIgnoreCase
                    Biblioteca.consultaFilme();
                    Biblioteca.primaEnter();
                    break;
                case 5: //top3
                    System.out.println("______________________________________________________");
                    System.out.println("EM CONSTRUCAO");
                    Biblioteca.primaEnter();
                    break;
                case 6: //reset
                    System.out.println("______________________________________________________");
                    System.out.println("EM CONSTRUCAO");
                    Biblioteca.primaEnter();
                    break;
                default:
                    Biblioteca.mensagemMenuDefault();
                    Biblioteca.primaEnter();
            }
        } while (opcaoUtilizador!= 0);
    }

    /**
     * Menu do Cliente
     */
    public static void clienteMenu() throws FileNotFoundException {
        int opcaoUtilizador;
        do {
            System.out.println("xxx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xxx");
            System.out.println("xxx                    Cliente                   xxx");
            System.out.println("xxx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xxx");
            System.out.println("--Bem Vindo ao Menu do Cliente Cinema Grande Ecrã!--");
            System.out.println("----------------------------------------------------");
            System.out.println("-- O que deseja fazer?                            --");
            System.out.println("----------------------------------------------------");
            System.out.println("[1] Criar uma Nova Conta"); //feito
            System.out.println("[2] Consultar Cartaz Cinematográfico"); //feito
            System.out.println("[3] Pesquisar Filmes"); //feito
            System.out.println("[4] Visualizar Mapa de Assentos de uma sala"); //feito
            System.out.println("[5] Reservar Bilhetes"); // EM CONSTRUCAO
            System.out.println("[6] Receber Recomendação de Filmes"); // EM CONSTRUCAO
            System.out.println("[7] Participar de um Quiz Cinematográfico"); // EM CONSTRUCAO
            System.out.println("____________________________________________________");
            System.out.println("[0] Retornar ao Menu Principal");
            System.out.println("----------------------------------------------------");
            opcaoUtilizador = Biblioteca.leInteiro("-- Introduza uma opção válida: ");
            System.out.println("----------------------------------------------------");

            switch (opcaoUtilizador) {
                case 0:
                    System.out.println("Escolheu Retornar");
                    Biblioteca.encerraMenu(); //volta ao menu principal
                    break;
                case 1:
                    Biblioteca.novoRegisto();
                    Biblioteca.primaEnter(); // pausa (solicita ENTER para continuar)
                    break;
                case 2:
                    Biblioteca.leFicheiroImprimeNaConsola("Ficheiro/GrandeEcra_Cartaz.txt");
                    Biblioteca.primaEnter();
                    break;
                case 3:
                    Biblioteca.consultaGenero();
                    Biblioteca.primaEnter();
                    break;
                case 4:
                    Biblioteca.consultaMapaAssentos();
                    Biblioteca.primaEnter();
                    break;
                case 5: //reservar bilhetes
                    System.out.println("______________________________________________________");
                    System.out.println("EM CONSTRUCAO");
                    Biblioteca.primaEnter();
                    break;
                case 6:
                    System.out.println("______________________________________________________");
                    System.out.println("EM CONSTRUCAO");
                    Biblioteca.primaEnter();
                    break;
                case 7:
                    System.out.println("______________________________________________________");
                    System.out.println("EM CONSTRUCAO");
                    Biblioteca.primaEnter();
                    break;
                default:
                    Biblioteca.mensagemMenuDefault();
                    Biblioteca.primaEnter();
            }
        } while (opcaoUtilizador!= 0);
    }
}