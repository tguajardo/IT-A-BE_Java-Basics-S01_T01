package cat.itacademy.s01.t01.level3.exercise1;

import java.util.Scanner;


public class Main {


    public static void addWriter(Scanner scanner, NewsRoom newsRoom) {
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("DNI: ");
        String dni = scanner.nextLine();

        if (newsRoom.addWriter(name, dni)) {
            System.out.println("Writer added.");
        } else {
            System.out.println("Invalid or already existing DNI.");
        }
    }

    public static void deleteWriter(Scanner scanner, NewsRoom newsRoom) {
        System.out.print("DNI: ");
        String dni = scanner.nextLine();

        if (newsRoom.removeWriter(dni)) {
            System.out.println("Writer removed.");
        } else {
            System.out.println("Invalid or not existing DNI.");
        }
    }

    private static Writer askWriter(Scanner scanner, NewsRoom newsRoom) {
        System.out.print("Writer's DNI: ");
        String dni = scanner.nextLine().trim().toUpperCase();

        Writer writer = NewsRoom.findWriterByDni(dni, newsRoom.getWriters());
        if (writer == null) {
            System.out.println("Writer not found.");
        }
        return writer;
    }

    public static void addNews(Scanner scanner, NewsRoom newsRoom) {
        Writer writer = askWriter(scanner, newsRoom);
        if (writer == null) return;

        SportNews news = writer.createSportNew(scanner);
        if (news == null) {
            System.out.println("Invalid sport option.");
            return;
        }
        writer.addSportNew(news);
        System.out.println("News added.");
    }

    public static void delNews(Scanner scanner, NewsRoom newsRoom) {
        Writer writer = askWriter(scanner, newsRoom);
        if (writer == null) return;

        System.out.print("News title: ");
        String title = scanner.nextLine();
        writer.deleteSportNew(title);
    }

    public static void showNews(Scanner scanner, NewsRoom newsRoom) {
        Writer writer = askWriter(scanner, newsRoom);
        if (writer == null) return;

        writer.showAllNews();
    }

    public static void getNewsPoints(Scanner scanner, NewsRoom newsRoom) {
        Writer writer = askWriter(scanner, newsRoom);
        if (writer == null) return;

        System.out.print("News title: ");
        SportNews news = writer.findNewsByTitle(scanner.nextLine());
        if (news == null) {
            System.out.println("News not found.");
            return;
        }
        System.out.println("Points: " + news.calculateNewsPoints());
    }

    public static void getNewsPrice(Scanner scanner, NewsRoom newsRoom) {
        Writer writer = askWriter(scanner, newsRoom);
        if (writer == null) return;

        System.out.print("News title: ");
        SportNews news = writer.findNewsByTitle(scanner.nextLine());
        if (news == null) {
            System.out.println("News not found.");
            return;
        }
        System.out.println("Price: " + news.calculateNewsPrice() + " €");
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
                    addWriter(scanner, newsRoom);
                    break;
                case 2:
                    deleteWriter(scanner, newsRoom);
                    break;
                case 3:
                    addNews(scanner, newsRoom);
                    break;
                case 4:
                    delNews(scanner, newsRoom);
                    break;
                case 5:
                    showNews(scanner, newsRoom);
                    break;
                case 6:
                    getNewsPoints(scanner,newsRoom);
                    break;
                case 7:
                    getNewsPrice(scanner, newsRoom);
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
