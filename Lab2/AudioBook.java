
public class AudioBook extends Book {

    private String narrator;
    private int duration;

    public AudioBook(String title, String author, int year, String narrator, int duration) {
        super(title, author, year);
        this.narrator = narrator;
        this.duration = duration;
    }

    public AudioBook() {
        super();
        narrator = "Неизвестно";
        duration = 0;
    }

    @Override
    public void showInfo() {
        System.out.println("Аудиокнига: " + title +
                ", автор: " + author +
                ", год: " + year +
                ", диктор: " + narrator +
                ", длительность: " + duration);
    }


}

