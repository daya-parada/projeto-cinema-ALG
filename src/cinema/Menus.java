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
                    System.out.println("Ooops! Esta opção não é válida.");
                    System.out.println("O Menu Principal será agora reiniciado.");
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
            System.out.println("[1] Consultar Ficheiros");
            System.out.println("[2] Consultar Estatísticas Gerais de Vendas");
            System.out.println("[3] Consultar Receita por Sala");
            System.out.println("[4] Consultar Receita por Filme");
            System.out.println("[5] Ver Top 3 Filmes de maior receita"); // deixar para o final
            System.out.println("[6] Fazer reset da lotação de uma sala"); // deixar para o final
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
                    Biblioteca.primaEnter(); // pausa (solicita ENTER para continuar)
                    break;
                case 3:
                    Biblioteca.consultaSala();
                    Biblioteca.primaEnter(); // pausa (solicita ENTER para continuar)
                    break;
                case 4: //utilizar equalsIgnoreCase
                    Biblioteca.consultaFilme();
                    Biblioteca.primaEnter(); // pausa (solicita ENTER para continuar)
                    break;
                case 5: //top3
                    Biblioteca.primaEnter(); // pausa (solicita ENTER para continuar)
                    break;
                case 6: //reset
                    Biblioteca.primaEnter(); // pausa (solicita ENTER para continuar)
                    break;
                default:
                    System.out.println("Ooops! Esta opção não é válida.");
                    System.out.println("O Menu da Equipa de Administração será agora reiniciado.");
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
            System.out.println("[1] Criar uma Nova Conta");
            System.out.println("[2] Consultar Cartaz Cinematográfico");
            System.out.println("[3] Pesquisar Filmes");
            System.out.println("[4] Visualizar Mapa de Assentos de uma sala");
            System.out.println("[5] Reservar Bilhetes"); // deixar para o final
            System.out.println("[6] Receber Recomendação de Filmes");
            System.out.println("[7] Participar de um Quiz Cinematográfico");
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
                case 1: //nova conta
                    break;
                case 2: //cartaz
                    break;
                case 3: //pesquisar filmes
                    break;
                case 4: //mapa de acentos
                    Biblioteca.consultaMapaAssentos();
                    Biblioteca.primaEnter(); // pausa (solicita ENTER para continuar)
                    break;
                case 5: //reservar bilhetes
                    break;
                case 6: //mapa de assentos
                    break;
                case 7: //recomendar filmes
                    break;
                default:
                    System.out.println("Ooops! Esta opção não é válida.");
                    System.out.println("O Menu da Equipa do Cliente será agora reiniciado.");
            }
        } while (opcaoUtilizador!= 0);
    }
}