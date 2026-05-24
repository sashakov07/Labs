
public class Main {
    public static void main(String[] args) {

        AudioBook a = new AudioBook("1984", "Orwell", 1949, "Иванов", 500);
        Film f = new Film("Harry Potter", "Rowling", 2001, "Columbus", 120);
        Musical m = new Musical("Cats", "Webber", 1981, "Webber", 90);

        a.showInfo();
        f.showInfo();
        m.showInfo();

        System.out.println("Всего объектов: " + Book.getCount());
    }
}

