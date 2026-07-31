class Passenger extends Person {
    private String source, destination, ticketClass;
    private int fare;

    Passenger(String name, int age, String source, String destination,
              String ticketClass, int fare) {
        super(name, age);
        this.source = source;
        this.destination = destination;
        this.ticketClass = ticketClass;
        this.fare = fare;
    }

    @Override
    public void displayTicket() {
        System.out.println("\nPassenger : " + getName());
        System.out.println("Age       : " + getAge());
        System.out.println("Route     : " + source + " -> " + destination);
        System.out.println("Class     : " + ticketClass);
        System.out.println("Fare      : Rs." + fare);
    }
}
