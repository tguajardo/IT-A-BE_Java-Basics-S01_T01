package cat.itacademy.s01.t01.level3.exercise1;

public class MotoNews extends SportNews {
    private String team;

    public MotoNews(String title, String team) {
        super(title);
        this.team = team;
    }

    @Override
    public double calculateNewsPrice() {
        double price = 100;

        if (team.equalsIgnoreCase("Honda") ||
                team.equalsIgnoreCase("Yamaha")) {
            price += 50;
        }
        return price;
    }

    @Override
    public int calculateNewsPoints() {
        int points = 3;

        if (team.equalsIgnoreCase("Honda") ||
                team.equalsIgnoreCase("Yamaha")) {
            points += 3;
        }

        return points;
    }
}
