
public class Film extends Book {

    private String director;
    private int duration;

    public Film(String title, String author, int year, String director, int duration) {
        super(title, author, year);
        this.director = director;
        this.duration = duration;
    }

    @Override
    public void showInfo() {
        System.out.println("Фильм: " + title +
                ", режиссер: " + director +
                ", год: " + year +
                ", длительность: " + duration);
    }


}

