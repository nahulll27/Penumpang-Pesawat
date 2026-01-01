public class Main {
    public static void main(String[] args) {
        Flight flight = new Flight();

        flight.addPassenger("wawa");
        flight.addPassenger("najwa");
        flight.addPassenger("nahul");

        flight.displayPassengers();

        flight.removePassenger("nahul");

        flight.displayPassengers();
    }
}

