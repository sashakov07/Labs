
public abstract class Book {

    protected String title;
    protected String author;
    protected int year;

    protected static int count = 0; // счетчик объектов

    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
        count++;
    }

    public Book() {
        this("Без названия", "Неизвестно", 0);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public static int getCount() {
        return count;
    }

    // абстрактный метод
    public abstract void showInfo();
}

