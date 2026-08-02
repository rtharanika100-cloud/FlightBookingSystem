import java.util.*;
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BookingService service = new BookingService();

        System.out.println("Flight Booking System");

        System.out.print("Enter number of passengers: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            service.bookTicket(sc);
        }

        service.displayAll();
        sc.close();
    }
}
