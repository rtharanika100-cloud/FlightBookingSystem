import java.util.*;

class BookingService {

    HashMap<String, Integer> fareMap = new HashMap<>();
    ArrayList<Passenger> passengers = new ArrayList<>();

    BookingService() {
        fareMap.put("Chennai-Dubai", 100000);
        fareMap.put("Chennai-Singapore", 80000);
    }

    public void bookTicket(Scanner sc) {
        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Source: ");
        String source = sc.nextLine();

        System.out.print("Destination: ");
        String destination = sc.nextLine();

        String route = source + "-" + destination;

        if (!fareMap.containsKey(route)) {
            System.out.println("Route Not Available!");
            return;
        }

        System.out.print("Class (First/Economy): ");
        String ticketClass = sc.nextLine();

        int fare = fareMap.get(route);
        if (ticketClass.equalsIgnoreCase("First"))
            fare += 20000;

        passengers.add(new Passenger(name, age, source, destination, ticketClass, fare));
        System.out.println("Ticket Booked!");
    }

    public void displayAll() {
        for (Passenger p : passengers)
            p.displayTicket();
    }
}
