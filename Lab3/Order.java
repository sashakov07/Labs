
public class Order {
    private String items;
    private String deliveryAddress;
    private double totalAmount;
    private String status;

    public Order(String items, String deliveryAddress, double totalAmount) {
        this.items = items;
        this.deliveryAddress = deliveryAddress;
        this.totalAmount = totalAmount;
        this.status = "Новый";
    }


    @Override
    public String toString() {
        return "Заказ {" +
                "товары: '" + items + '\'' +
                ", адрес: '" + deliveryAddress + '\'' +
                ", сумма: " + totalAmount + " руб." +
                ", статус: '" + status + '\'' +
                '}';
    }
}