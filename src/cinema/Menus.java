package cinema;
import java.io.FileNotFoundException;

public class Menus {

    /**
     * Menu Principal do programa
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
            System.out.println("____________________________________________________");
            System.out.println("[0] Encerrar");
            System.out.println("----------------------------------------------------");
            opcaoUtilizador = Biblioteca.lerInteiro("-- Introduza uma opção válida: ");
            System.out.println("----------------------------------------------------");

            switch (opcaoUtilizador) {
                case 0: // encerra o programa
                    System.out.println("xxx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xxx");
                    System.out.println("xxx                                              xxx");
                    System.out.println("xxx                  VOLTE SEMPRE!               xxx");
                    System.out.println("xxx                                              xxx");
                    System.out.println("xxx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xx==xxx");
                    break;
                case 1: // acessa o menu do administrador
                    Biblioteca.solicitaLogin();
                    break;
                case 2: //acessa o menu do cliente
                    Menus.clienteMenu();
                    break;
                default:
                    System.out.println("Ooops! Esta opção não é válida.");
                    System.out.println("O Menu Principal será agora reiniciado.");
            }
        } while (opcaoUtilizador!= 0);
    }

    /**
     * Menu do Administrador, com acesso protegido com login e senha
     * @throws FileNotFoundException
     */
    public static void adminMenu() throws FileNotFoundException {
        int opcaoUtilizador = 0;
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
            System.out.println("[5] Ver Top 3 Filmes de maior receita"); // deixar pro final
            System.out.println("[6] Fazer reset da lotação de uma sala"); // deixar pro final
            System.out.println("____________________________________________________");
            System.out.println("[0] Retornar ao Menu Principal");
            System.out.println("----------------------------------------------------");
            opcaoUtilizador = Biblioteca.lerInteiro("-- Introduza uma opção válida: ");
            System.out.println("----------------------------------------------------");

            switch (opcaoUtilizador) {
                case 0: //encerra o menu do administrador
                    System.out.println("Escolheu Retornar");
                    Biblioteca.encerraMenu();
                    break;
                case 1:
                    Biblioteca.menuListaDeFicheiros();
                    break;
                case 2:
                    Biblioteca.estatisticasGeraisDeVendas();
                    Biblioteca.primaEnter(); //solicita ENTER para continuar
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
                System.out.println("O Menu da Equipa de Administração será agora reiniciado.");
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
            System.out.println("[5] Reservar Bilhetes"); // deixar pro final
            System.out.println("[6] Receber Recomendação de Filmes");
            System.out.println("[7] Participar de um Quiz Cinematográfico");
            System.out.println("____________________________________________________");
            System.out.println("[0] Retornar ao Menu Principal");
            System.out.println("----------------------------------------------------");
            opcaoUtilizador = Biblioteca.lerInteiro("-- Introduza uma opção válida: ");
            System.out.println("----------------------------------------------------");

            switch (opcaoUtilizador) {
                case 0:
                    System.out.println("Escolheu Retornar");
                    Biblioteca.encerraMenu(); //volta ao menu principal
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
                    System.out.println("Ooops! Esta opção não é válida.");
                    System.out.println("O Menu da Equipa do Cliente será agora reiniciado.");
            }
        } while (opcaoUtilizador!= 0);
    }
}
