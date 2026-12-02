package cat.itacademy.s01.t01.level3.exercise1;

public class F1News extends SportNews {
    private String team;

    public F1News(String title, String team) {
        super(title);
        this.team = team;
    }

    @Override
    public double calculateNewsPrice() {
        double price = 100;

        if (team.equalsIgnoreCase("Ferrari") ||
            team.equalsIgnoreCase("Mercedes")) {
            price += 50;
        }
        return price;
    }

    @Override
    public int calculateNewsPoints() {
        int points = 4;

        if (team.equalsIgnoreCase("Ferrari") ||
            team.equalsIgnoreCase("Mercedes")) {
            points += 2;
        }

        return points;
    }
}
