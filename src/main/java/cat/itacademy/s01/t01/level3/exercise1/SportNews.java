package cat.itacademy.s01.t01.level3.exercise1;

public abstract class SportNews {
    protected String title;
    protected String text;

    public SportNews(String title){
        this.title = title;
        this.text = "";
    }

    public String getTitle() {
        return title;
    }

    public abstract double calculateNewsPrice();
    public abstract int calculateNewsPoints();
}
