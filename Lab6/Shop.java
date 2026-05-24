
import java.util.LinkedHashMap;
import java.util.Map;

public class Shop {

    public static void main(String[] args) {

        LinkedHashMap<String, Integer> sales = new LinkedHashMap<>();

        

        addSale(sales, "Apple");
        addSale(sales, "Banana");
        addSale(sales, "Apple");
        addSale(sales, "Orange");
        addSale(sales, "Banana");
        addSale(sales, "Pineapple");
        addSale(sales, "Apple");
        addSale(sales, "Banana");
        addSale(sales, "Apple");
        addSale(sales, "Orange");
        addSale(sales, "Banana");
        addSale(sales, "Apple");

        System.out.println("Проданные товары:");
        for (Map.Entry<String, Integer> entry : sales.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        String popular = "";
        int max = 0;

        for (Map.Entry<String, Integer> entry : sales.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
                popular = entry.getKey();
            }
        }

        System.out.println("Самый популярный товар: " + popular);


        int total = 0;
        for (int count : sales.values()) {
            total += count;
        }

        System.out.println("Общее количество продаж: " + total);
    }

    public static void addSale(LinkedHashMap<String, Integer> sales, String product) {

        if (sales.containsKey(product)) {
            sales.put(product, sales.get(product) + 1);
        } else {
            sales.put(product, 1);
        }
    }
}
