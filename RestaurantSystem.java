
import java.util.*;
public class RestaurantSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Setup tables
        List<Table> tables = new ArrayList<>();
        tables.add(new Table(1, "T1", 4));
        tables.add(new Table(2, "T2", 2));
        tables.add(new Table(3, "T3", 6));

        // Setup menu
        List<MenuItem> menu = new ArrayList<>();
        menu.add(new MenuItem(1, "Pizza", 250));
        menu.add(new MenuItem(2, "Pasta", 150));
        menu.add(new MenuItem(3, "Burger", 120));
        menu.add(new MenuItem(4, "Coke", 50));

        ReservationService reservationService = new ReservationService();
        OrderService orderService = new OrderService();

        System.out.println("=== Welcome to Restaurant Table Booking System ===");

        // Show tables
        System.out.println("Available Tables:");
        for (Table t : tables) {
            System.out.println(t.id + ". " + t.code + " (Capacity: " + t.capacity + ")");
        }

        // Input reservation details
        String customer;
        while (true) {
            System.out.print("Enter your name : ");
            customer = sc.nextLine();
            if (customer.matches("[a-zA-Z ]+")) break;
            System.out.println("Invalid input. Please enter letters only.");
        }

        int tableId;
        while (true) {
            System.out.print("Choose table ID: ");
            if (sc.hasNextInt()) {
                tableId = sc.nextInt();
                sc.nextLine(); // consume newline
                if (tableId >= 1 && tableId <= tables.size()) break;
            } else {
                sc.nextLine(); // clear invalid input
            }
            System.out.println("Invalid table ID. Please enter a number from 1 to " + tables.size());
        }

        // Reservation timing
        Calendar cal = Calendar.getInstance();
        Date from = cal.getTime();
        cal.add(Calendar.HOUR, 2);
        Date to = cal.getTime();

        Reservation reservation = new Reservation(tableId, customer, from, to, "BOOKED");
        reservationService.reserveTable(tables.get(tableId - 1), reservation);

        // Order placement
        System.out.println("\n--- Menu ---");
        for (MenuItem item : menu) {
            System.out.println(item.id + ". " + item.name + " - Rs." + item.price);
        }

        char more = 'y';
        while (more == 'y' || more == 'Y') {
            int itemId, qty;

            while (true) {
                System.out.print("Enter Menu Item ID: ");
                if (sc.hasNextInt()) {
                    itemId = sc.nextInt();
                    if (itemId >= 1 && itemId <= menu.size()) break;
                } else {
                    sc.nextLine();
                }
                System.out.println("Invalid item ID. Please enter a number from 1 to " + menu.size());
            }

            while (true) {
                System.out.print("Enter Quantity: ");
                if (sc.hasNextInt()) {
                    qty = sc.nextInt();
                    sc.nextLine();
                    if (qty > 0) break;
                } else {
                    sc.nextLine();
                }
                System.out.println("Invalid quantity. Please enter a positive number.");
            }

            orderService.addOrderItem(reservation.id, menu.get(itemId - 1), qty);

            System.out.print("Do you want to order more? (y/n): ");
            more = sc.nextLine().charAt(0);
        }

        // Checkout
        orderService.checkout(reservation.id);

        sc.close();
    }
}

