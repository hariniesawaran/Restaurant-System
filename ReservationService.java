import java.io.*;
import java.util.*;
class ReservationService {
    List<Reservation> reservations = new ArrayList<>();

    public void reserveTable(Table table, Reservation reservation) {
        reservations.add(reservation);
        System.out.println("Reservation confirmed for " + reservation.customer + " at " + table.code);
        saveToFile(reservation);
    }

    // Save reservation to file
    private void saveToFile(Reservation reservation) {
        try (FileWriter fw = new FileWriter("reservations.txt", true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {

            out.println(reservation.toString());
        } catch (IOException e) {
            System.out.println("Error saving reservation to file: " + e.getMessage());
        }
    }
}
