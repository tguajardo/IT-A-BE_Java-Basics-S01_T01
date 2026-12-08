package cat.itacademy.s01.t01.level3.exercise1;

import java.util.ArrayList;
import java.util.Scanner;

public class Writer {
    // Writer attributes
    private String name;
    private final String dni;

    private static double salary = 1500;

    private ArrayList<SportNews> sportNews;
    
    public Writer(String name, String dni){
        this.name = name;
        this.dni = dni;
        this.sportNews = new ArrayList<>();
    }

    public String getName(){
        return this.name;
    }
    public String getDni(){
        return this.dni;
    }
    public static double getSalary() { return salary;}

    // Static: raising the salary applies to every writer at once
    public static void setSalary(double newSalary) {
        salary = newSalary;
    }

    public void addSportNew(SportNews news) {
        sportNews.add(news);
    }

    public SportNews findNewsByTitle(String title) {
        for (SportNews news : sportNews) {
            if (news.getTitle().equalsIgnoreCase(title)) {
                return news;
            }
        }
        return null;
    }
    // Valid DNI checker

    public static boolean isValidDni(String dni) {
        String LETTERS = "TRWAGMYFPDXBNJZSQVHLCKE";

        if (dni == null) {
            return false;
        }

        dni = dni.trim().toUpperCase();

        if (!dni.matches("\\d{8}[A-Z]")) {
            return false;
        }

        int number = Integer.parseInt(dni.substring(0, 8));
        char expectedLetter = LETTERS.charAt(number % 23);
        char providedLetter = dni.charAt(8);

        return expectedLetter == providedLetter;
    }

    public SportNews createSportNew(Scanner scanner){
        System.out.println("Please select the sport: ");
        System.out.println("1. Football.");
        System.out.println("2. Basketball.");
        System.out.println("3. F1.");
        System.out.println("4. Tennis.");
        System.out.println("5. MotoSports.");
        int option = scanner.nextInt();
        scanner.nextLine();

        System.out.print("New's title: ");
        String title = scanner.nextLine();

        String competition, club, player, team;
        switch (option) {
            case 1:
                System.out.print("Competition: ");
                competition = scanner.nextLine();
                System.out.print("Club: ");
                club = scanner.nextLine();
                System.out.print("Player: ");
                player = scanner.nextLine();
                return new FootballNews(title, competition, club, player);
            case 2:
                System.out.print("Competition: ");
                competition = scanner.nextLine();
                System.out.print("Club: ");
                club = scanner.nextLine();
                return new BasquetNews(title, competition, club);
            case 3:
                System.out.print("Team: ");
                team = scanner.nextLine();
                return new F1News(title, team);
            case 4:
                System.out.print("Competition: ");
                competition = scanner.nextLine();
                System.out.print("Player: ");
                player = scanner.nextLine();
                return new TennisNews(title, competition, player);
            case 5:
                System.out.print("Team: ");
                team = scanner.nextLine();
                return new MotoNews(title, team);
            default:
                return null;
        }
    }

    public void deleteSportNew(String title){
        if(sportNews.removeIf(n -> title.equalsIgnoreCase(n.getTitle()))){
            System.out.println("New deleted.");
            return;
        }
        System.out.println("New not found.");
    }

    public void showAllNews() {
        if (sportNews.isEmpty()) {
            System.out.println("This writer has no news.");
            return;
        }
        for (SportNews sNews : sportNews) {
            System.out.println("Titular: " + sNews.getTitle());
        }
    }
}
