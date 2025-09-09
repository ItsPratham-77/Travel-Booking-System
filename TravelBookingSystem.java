import java.util.*;

class Flight {
    String flightNo;
    String destination;
    String date;
    double price;

    public Flight(String flightNo, String destination, String date, double price) {
        this.flightNo = flightNo;
        this.destination = destination;
        this.date = date;
        this.price = price;
    }

    public String toString() {
        return "Flight " + flightNo + " to " + destination + " on " + date + " | $" + price;
    }
}

class Hotel {
    String name;
    String location;
    int nights;
    double pricePerNight;

    public Hotel(String name, String location, int nights, double pricePerNight) {
        this.name = name;
        this.location = location;
        this.nights = nights;
        this.pricePerNight = pricePerNight;
    }

    public String toString() {
        return nights + " nights at " + name + " (" + location + ") | $" + (nights * pricePerNight);
    }
}

class Transport {
    String type;
    String date;
    double price;

    public Transport(String type, String date, double price) {
        this.type = type;
        this.date = date;
        this.price = price;
    }

    public String toString() {
        return type + " on " + date + " | $" + price;
    }
}

public class TravelBookingSystem {
    static Scanner sc = new Scanner(System.in);
    static List<Flight> flights = new ArrayList<>();
    static List<Hotel> hotels = new ArrayList<>();
    static List<Transport> transports = new ArrayList<>();

    public static void main(String[] args) {
        int choice = -1;
        while (choice != 0) {
            System.out.println("\n==== Travel Booking System ====");
            System.out.println("1. Book Flight");
            System.out.println("2. Book Hotel");
            System.out.println("3. Book Transport");
            System.out.println("4. View Bookings");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume

            switch (choice) {
                case 1: bookFlight(); break;
                case 2: bookHotel(); break;
                case 3: bookTransport(); break;
                case 4: viewBookings(); break;
                case 0: System.out.println("Goodbye!"); break;
                default: System.out.println("Invalid option!");
            }
        }
    }

    static void bookFlight() {
        System.out.print("Flight Number: ");
        String fno = sc.nextLine();
        System.out.print("Destination: ");
        String dest = sc.nextLine();
        System.out.print("Date (yyyy-mm-dd): ");
        String date = sc.nextLine();
        System.out.print("Price: ");
        double price = sc.nextDouble(); sc.nextLine();

        flights.add(new Flight(fno, dest, date, price));
        System.out.println("Flight booked successfully!");
    }

    static void bookHotel() {
        System.out.print("Hotel Name: ");
        String hname = sc.nextLine();
        System.out.print("Location: ");
        String loc = sc.nextLine();
        System.out.print("Number of Nights: ");
        int nights = sc.nextInt();
        System.out.print("Price per Night: ");
        double price = sc.nextDouble(); sc.nextLine();

        hotels.add(new Hotel(hname, loc, nights, price));
        System.out.println("Hotel booked successfully!");
    }

    static void bookTransport() {
        System.out.print("Transport Type (Car/Bus/Taxi): ");
        String type = sc.nextLine();
        System.out.print("Date (yyyy-mm-dd): ");
        String date = sc.nextLine();
        System.out.print("Price: ");
        double price = sc.nextDouble(); sc.nextLine();

        transports.add(new Transport(type, date, price));
        System.out.println("Transport booked successfully!");
    }

    static void viewBookings() {
        System.out.println("\n--- My Bookings ---");

        if (flights.isEmpty() && hotels.isEmpty() && transports.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }

        if (!flights.isEmpty()) {
            System.out.println("\nFlights:");
            for (Flight f : flights) {
                System.out.println(f);
            }
        }

        if (!hotels.isEmpty()) {
            System.out.println("\nHotels:");
            for (Hotel h : hotels) {
                System.out.println(h);
            }
        }

        if (!transports.isEmpty()) {
            System.out.println("\nTransport:");
            for (Transport t : transports) {
                System.out.println(t);
            }
        }
    }
}
