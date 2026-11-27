package cinema;

import java.util.Scanner;

public class Menu {
     public static void mainMenu() {

         Scanner input = new Scanner(System.in);
         while (true) {
             System.out.println("menu");
             int opcaoUtilizador = input.nextInt();

             switch (opcaoUtilizador) {
                 case 0:
                     System.out.println("sair");
                     return;
                 case 1: //admin
                     Menu.adminMenu();
                     break;
                 case 2: //cliente
                     Menu.clienteMenu();
                     break;
                 case 3: //quiz
                     break;
                 default:
                     System.out.println("Opção inválida");
             }
         }
     }

    public static void adminMenu() {
        Scanner input = new Scanner(System.in);
        while (true) {
            System.out.println("adminMenu");
            int opcaoUtilizador = input.nextInt();

            switch (opcaoUtilizador) {
                case 0:
                    System.out.println("return");
                    return;
            default:
                    System.out.println("Opção inválida");
            }
        }
    }

    public static void clienteMenu() {
        Scanner input = new Scanner(System.in);
        while (true) {
            System.out.println("ClienteMenu");
            int opcaoUtilizador = input.nextInt();

            switch (opcaoUtilizador) {
                case 0:
                    System.out.println("return");
                    return;
                default:
                    System.out.println("Opção inválida");
            }
        }
    }

}
