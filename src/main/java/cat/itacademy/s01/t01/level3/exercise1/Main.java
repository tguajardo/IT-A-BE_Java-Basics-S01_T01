package cat.itacademy.s01.t01.level3.exercise1;

import java.util.ArrayList;
import java.util.Scanner;


public class Main {


    public static void addWriter(Scanner scanner, ArrayList<Writer> writers) {
    }

    public static void deleteWriter(Scanner scanner, ArrayList<Writer> writers) {
    }

    public static void addNews(Scanner scanner, ArrayList<Writer> writers) {
    }

    public static void delNews(Scanner scanner, ArrayList<Writer> writers) {
    }

    public static void showNews(Scanner scanner, ArrayList<Writer> writers) {
    }

    public static void getNewsPoints(Scanner scanner, ArrayList<Writer> writers) {
    }

    public static void getNewsPrice(Scanner scanner, ArrayList<Writer> writers) {
    }

    public static void main(String[] args) {
        NewsRoom newsRoom = new NewsRoom();
        Scanner scanner = new Scanner(System.in);
        int option;

        do {
            System.out.println("----MENU----");
            System.out.println("1. Introduir redactor.");
            System.out.println("2. Eliminar redactor.");
            System.out.println("3. Introduir notícia a un redactor.");
            System.out.println("4. Eliminar notícia .");
            System.out.println("5. Mostrar totes les notícies d’un redactor.");
            System.out.println("6. Calcular puntuació d’una notícia.");
            System.out.println("7. Calcular preu d’una notícia.");
            System.out.println("0. Salir del programa.");
            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1:
                    addWriter(scanner, newsRoom.getWriters());
                    break;
                case 2:
                    deleteWriter(scanner, newsRoom.getWriters());
                    break;
                case 3:
                    addNews(scanner, newsRoom.getWriters());
                    break;
                case 4:
                    delNews(scanner, newsRoom.getWriters());
                    break;
                case 5:
                    showNews(scanner, newsRoom.getWriters());
                    break;
                case 6:
                    getNewsPoints(scanner,newsRoom.getWriters());
                    break;
                case 7:
                    getNewsPrice(scanner, newsRoom.getWriters());
                    break;

                case 0:
                    System.out.println("Saliendo del programa.");
                    break;
                default:
                    System.out.println("Opcion invalida.");

            }

        } while (option != 0);
        scanner.close();
    }


}
