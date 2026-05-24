
import java.util.HashMap;
import java.util.Map;

public class OrderTracker {

    private HashMap<Integer, Order> orders = new HashMap<>();


    public void addOrder(int orderId, Order order) {
        orders.put(orderId, order);
        System.out.println("Заказ #" + orderId + " успешно добавлен.");
    }


    public Order getOrder(int orderId) {
        return orders.get(orderId);
    }


    public void deleteOrder(int orderId) {
        if (orders.containsKey(orderId)) {
            orders.remove(orderId);
            System.out.println("Заказ #" + orderId + " удален.");
        } else {
            System.out.println("Заказ #" + orderId + " не найден.");
        }
    }


    public void printAllOrders() {
        System.out.println("--- Список всех заказов ---");
        for (Map.Entry<Integer, Order> entry : orders.entrySet()) {
            System.out.println("ID: " + entry.getKey() + " | " + entry.getValue());
        }
    }
}
