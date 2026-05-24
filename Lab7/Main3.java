
import java.util.ArrayList;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

class Product {
    private String name;
    private int weight;

    public Product(String name, int weight) {
        this.name = name;
        this.weight = weight;
    }

    public String getName() {
        return name;
    }

    public int getWeight() {
        return weight;
    }
}

class Warehouse {

    private ArrayList<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public Product getProduct() {

        if (products.size() == 0) {
            return null;
        }

        Product product = products.get(0);
        products.remove(0);

        return product;
    }

    public boolean isEmpty() {
        return products.size() == 0;
    }
}

class Loader extends Thread {

    private Warehouse warehouse;

    private static int totalWeight = 0;

    private static ReentrantLock lock = new ReentrantLock();

    private static Condition condition = lock.newCondition();

    public Loader(String name, Warehouse warehouse) {
        super(name);
        this.warehouse = warehouse;
    }

    public void run() {

        while (true) {

            lock.lock();

            try {

                if (warehouse.isEmpty()) {
                    break;
                }

                Product product = warehouse.getProduct();

                if (product == null) {
                    break;
                }

                while (totalWeight + product.getWeight() > 150) {

                    System.out.println("Товары отправлены. Вес: " + totalWeight);

                    totalWeight = 0;

                    condition.signalAll();

                    condition.await();
                }

                totalWeight += product.getWeight();

                System.out.println(
                        getName() +
                                " взял " +
                                product.getName() +
                                " весом " +
                                product.getWeight()
                );

                System.out.println("Общий вес: " + totalWeight);

                if (totalWeight >= 150) {

                    System.out.println("Машина заполнена");

                    totalWeight = 0;

                    condition.signalAll();
                }

            } catch (InterruptedException e) {

                System.out.println(e.getMessage());

            } finally {

                lock.unlock();
            }

            try {

                Thread.sleep(500);

            } catch (InterruptedException e) {

                System.out.println(e.getMessage());
            }
        }

        System.out.println(getName() + " закончил работу");
    }
}

class Main3 {

    public static void main(String[] args) {

        Warehouse warehouse = new Warehouse();

        warehouse.addProduct(new Product("Телевизор", 40));
        warehouse.addProduct(new Product("Ноутбук", 10));
        warehouse.addProduct(new Product("Шкаф", 80));
        warehouse.addProduct(new Product("Стол", 30));
        warehouse.addProduct(new Product("Микроволновка", 20));
        warehouse.addProduct(new Product("Холодильник", 70));

        Loader loader1 = new Loader("Грузчик 1", warehouse);
        Loader loader2 = new Loader("Грузчик 2", warehouse);
        Loader loader3 = new Loader("Грузчик 3", warehouse);

        loader1.start();
        loader2.start();
        loader3.start();
    }
}