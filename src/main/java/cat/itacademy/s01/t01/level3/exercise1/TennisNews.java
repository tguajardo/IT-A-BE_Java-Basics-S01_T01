package cat.itacademy.s01.t01.level3.exercise1;

public class TennisNews extends SportNews {
    private String competition;
    private String player;

    public TennisNews(String title, String competition, String player) {
        super(title);
        this.competition = competition;
        this.player = player;
    }

    @Override
    public double calculateNewsPrice() {
        double price = 150;

        if (player.equalsIgnoreCase("Federer") ||
            player.equalsIgnoreCase("Nadal") ||
            player.equalsIgnoreCase("Djokovic")) {
            price += 100;
        }
        return price;
    }

    @Override
    public int calculateNewsPoints() {
        int points = 4;

        if (player.equalsIgnoreCase("Federer") ||
                player.equalsIgnoreCase("Nadal") ||
                player.equalsIgnoreCase("Djokovic")) {
            points += 3;
        }

        return points;
    }
}
