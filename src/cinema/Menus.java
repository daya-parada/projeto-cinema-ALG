package cinema;

import java.io.FileNotFoundException;

public class Menus {

    /**
     * Menu Switch Case principal
     */
    public static void mainMenu() throws FileNotFoundException {
        int opcaoUtilizador = 0;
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
            System.out.println("[0] Encerrar");
            System.out.println("----------------------------------------------------");
            opcaoUtilizador = Biblioteca.lerInteiro("Introduza uma opção válida: ");
            System.out.println("----------------------------------------------------");

            switch (opcaoUtilizador) {
                case 0:
                    System.out.println("xxx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xxx");
                    System.out.println("xxx                                              xxx");
                    System.out.println("xxx                  VOLTE SEMPRE!               xxx");
                    System.out.println("xxx                                              xxx");
                    System.out.println("xxx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xxx");
                    break;
                case 1: //admin
                    //solicitar login e senha
                    Menus.adminMenu();
                    break;
                case 2: //cliente
                    Menus.clienteMenu();
                    break;
                default:
                    System.out.println("Ooops! Esta opção não é válida. O Menu Principal será agora reiniciado.");
                    System.out.println("----------------------------------------------------");
            }
        } while (opcaoUtilizador!= 0);
    }


    public static void adminMenu() throws FileNotFoundException {
        int opcaoUtilizador = 0;
        do {
            System.out.println("xxx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xxx");
            System.out.println("xxx                 Administração                xxx");
            System.out.println("xxx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xxx");
            System.out.println("----Bem Vindo ao Menu da Equipa de Adminstração!----");
            System.out.println("----------------------------------------------------");
            System.out.println("-- O que deseja fazer?                            --");
            System.out.println("----------------------------------------------------");
            System.out.println("[1] Consultar Ficheiros");
            System.out.println("[2] Consultar Estatísticas Gerais de Vendas");
            System.out.println("[3] Consultar Receita por Sala");
            System.out.println("[4] Consultar Receita por Filme");
            System.out.println("[5] Ver Top 3 Filmes de maior receita"); //fim
            System.out.println("[6] Resetar a lotação de uma sala"); //fim
            System.out.println("[0] Retornar ao Menu Principal");
            System.out.println("----------------------------------------------------");
            opcaoUtilizador = Biblioteca.lerInteiro("Introduza uma opção válida: ");
            System.out.println("----------------------------------------------------");

            switch (opcaoUtilizador) {
                case 0:
                    System.out.println("OK! Escolheu retornar ao Menu Principal...");
                    System.out.println("O Menu Principal será agora reiniciado.");
                    System.out.println("----------------------------------------------------");
                    break;
                case 1:
                    Biblioteca.menuFicheiros();
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    break;
                case 6:
                    break;
            default:
                System.out.println("Ooops! Esta opção não é válida.");
                System.out.println("O Menu da Administração será agora reiniciado.");
                System.out.println("----------------------------------------------------");
            }
        } while (opcaoUtilizador!= 0);
    }

    public static void clienteMenu() throws FileNotFoundException {
        int opcaoUtilizador = 0;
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
            System.out.println("[4] Visualizar Mapa de Acentos de uma sala");
            System.out.println("[5] Reservar Bilhetes"); // final
            System.out.println("[6] Receber Recomendação de Filmes");
            System.out.println("[7] Participar de um Quiz Cinematográfico");
            System.out.println("[0] Retornar ao Menu Principal");
            System.out.println("----------------------------------------------------");
            opcaoUtilizador = Biblioteca.lerInteiro("Introduza uma opção válida: ");
            System.out.println("----------------------------------------------------");

            switch (opcaoUtilizador) {
                case 0:
                    System.out.println("OK! Escolheu retornar ao Menu Principal...");
                    System.out.println("O Menu Principal será agora reiniciado.");
                    System.out.println("----------------------------------------------------");
                    break;
                case 1:
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    break;
                case 6:
                    break;
                case 7:
                    break;
                default:
                    System.out.println("Ooops! Esta opção não é válida. O Menu dos Clientes será agora reiniciado.");
                    System.out.println("----------------------------------------------------");
            }
        } while (opcaoUtilizador!= 0);
    }
}
