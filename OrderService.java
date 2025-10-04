
import java.util.*;
class OrderService {
    Map<Integer, List<OrderItem>> orders = new HashMap<>();

    public void addOrderItem(int reservationId, MenuItem item, int qty) {
        orders.putIfAbsent(reservationId, new ArrayList<>());
        orders.get(reservationId).add(new OrderItem(item, qty));
        System.out.println("Added " + qty +" "+ item.name + " to order.");
    }

    public void checkout(int reservationId) {
        if (!orders.containsKey(reservationId)) {
            System.out.println("No items ordered.");
            return;
        }

        double total = 0;
        System.out.println("\n----- Final Bill -----");
        for (OrderItem oi : orders.get(reservationId)) {
            double cost = oi.item.price * oi.quantity;
            total += cost;
            System.out.println(oi.item.name + " x " + oi.quantity + " = " + cost);
        }
        System.out.println("TOTAL: " + total);
        System.out.println("----------------------");
    }
}
