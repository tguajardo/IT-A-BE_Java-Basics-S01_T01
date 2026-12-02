package cat.itacademy.s01.t01.level3.exercise1;

public class BasquetNews extends SportNews {
    private String competition;
    private String club;

    public BasquetNews(String title, String competition, String club) {
        super(title);
        this.competition = competition;
        this.club = club;
    }

    @Override
    public double calculateNewsPrice() {
        double price = 250;

        if (competition.equalsIgnoreCase("Eurolliga")) {
            price += 75;
        }
        if (club.equalsIgnoreCase("Barça") || club.equalsIgnoreCase("Real")) {
            price += 75;
        }
        return price;
    }

    @Override
    public int calculateNewsPoints() {
        int points = 4;

        if (competition.equalsIgnoreCase("Eurolliga")) {
            points += 3;
        }
        if (competition.equalsIgnoreCase("ACB")) {
            points += 2;
        }
        if (club.equalsIgnoreCase("Barça") || club.equalsIgnoreCase("Real")) {
            points++;
        }

        return points;
    }
}
