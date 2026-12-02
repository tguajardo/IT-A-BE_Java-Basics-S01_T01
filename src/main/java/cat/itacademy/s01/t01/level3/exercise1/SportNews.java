package cat.itacademy.s01.t01.level3.exercise1;

public abstract class SportNews {
    protected String title;
    protected String text;
    protected double price;
    protected int points;

    public SportNews(String title){
        this.title = title;
        this.text = "";
    }

    public abstract double calculateNewsPrice();
    public abstract int calculateNewsPoints();
}
