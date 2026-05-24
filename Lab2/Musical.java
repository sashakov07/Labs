
public class Musical extends Book {

    private String composer;
    private int duration;

    public Musical(String title, String author, int year, String composer, int duration) {
        super(title, author, year);
        this.composer = composer;
        this.duration = duration;
    }

    @Override
    public void showInfo() {
        System.out.println("Мюзикл: " + title +
                ", композитор: " + composer +
                ", год: " + year +
                ", длительность: " + duration);
    }


}

