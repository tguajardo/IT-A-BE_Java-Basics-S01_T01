package cat.itacademy.s01.t01.level3.exercise1;

public class FootballNews extends SportNews{
    private String competition;
    private String club;
    private String player;

    public FootballNews(String title, String competition, String club, String player){
        super(title);
        this.competition = competition;
        this.club = club;
        this.player = player;
    }

    @Override
    public double calculateNewsPrice() {
        double price = 300;

        if (competition.equalsIgnoreCase("Lliga de Campions")) {
            price += 100;
        }
        if (club.equalsIgnoreCase("Barça") || club.equalsIgnoreCase("Real")) {
            price += 100;
        }
        if (player.equalsIgnoreCase("Ferran Torres") || player.equalsIgnoreCase("Benzema")) {
            price += 50;
        }
        return price;
    }

    @Override
    public int calculateNewsPoints() {
        int points = 5;

        if (competition.equalsIgnoreCase("Lliga de Campions")) {
            points += 3;
        }
        if (competition.equalsIgnoreCase("Lliga")) {
            points += 2;
        }
        if (club.equalsIgnoreCase("Barça") || club.equalsIgnoreCase("Real")) {
            points++;
        }
        if (player.equalsIgnoreCase("Ferran Torres") || player.equalsIgnoreCase("Benzema")) {
            points++;
        }
        return points;
    }
}
