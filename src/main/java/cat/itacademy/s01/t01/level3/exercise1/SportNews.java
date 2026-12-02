package cat.itacademy.s01.t01.level3.exercise1;

public abstract class SportNews {
    private String title;
    private String text = "";

    public SportNews(String title){
        this.title = title;
    }

    public abstract double calculateNewsPrice();
    public abstract int calculateNewsPoints();
}
