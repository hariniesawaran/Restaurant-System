
import java.text.SimpleDateFormat;
import java.util.*;
class Reservation {
    private static int counter = 1;  // auto-increment unique ID
    int id;
    int tableId;
    String customer;
    Date from;
    Date to;
    String status;
    Date createdAt;

    public Reservation(int tableId, String customer, Date from, Date to, String status) {
        this.id = counter++;  // assign unique ID
        this.tableId = tableId;
        this.customer = customer;
        this.from = from;
        this.to = to;
        this.status = status;
        this.createdAt = new Date();
    }

    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return "Reservation ID: " + id + "\n"
                + "Customer: " + customer + "\n"
                + "Table: T" + tableId + "\n"
                + "From: " + sdf.format(from) + "\n"
                + "To: " + sdf.format(to) + "\n"
                + "Status: " + status + "\n"
                + "Created At: " + sdf.format(createdAt) + "\n"
                + "-------------------------------------\n";
    }
}
