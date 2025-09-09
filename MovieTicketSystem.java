import java.util.*;

//class function
class MovieTicket{
    String movieName = "unknown";
    String theatreName;
    int seatNumber;
    double price;

    //default constructor
    MovieTicket(){
        this.movieName = "Unknown";
        this.theatreName = "Not Assigned";
        this.seatNumber = 0;
        this.price = 0.0;
    }
    //named constructor
    MovieTicket(String movieName){
        this.movieName = movieName;
        this.theatreName = "Not Assigned";
        this.seatNumber = 0;
        this.price = 200.0;
    }

    MovieTicket(String movieName, int seatNumber) {
        this.movieName = movieName;
        this.seatNumber = seatNumber;
        this.theatreName = "PVR";
        this.price = 200.0;
    }

    // sets all details.
    MovieTicket(String movieName, String theatreName, int seatNumber, double price) {
        this.movieName = movieName;
        this.theatreName = theatreName;
        this.seatNumber = seatNumber;
        this.price = price;
    }

    // Method to display ticket details
    void printTicket() {
        System.out.println("----- Movie Ticket -----");
        System.out.println("Movie: " + movieName);
        System.out.println("Theatre: " + theatreName);
        System.out.println("Seat Number: " + seatNumber);
        System.out.println("Price: Rs. " + price);
        System.out.println("------------------------");
    }
}

// Main class
public class MovieTicketSystem {
    public static void main(String[] args) {
        MovieTicket t1 = new MovieTicket();
        MovieTicket t2 = new MovieTicket("Inception");
        MovieTicket t3 = new MovieTicket("Avengers", 12);
        MovieTicket t4 = new MovieTicket("Interstellar", "IMAX", 25, 500);

        t1.printTicket();
        t2.printTicket();
        t3.printTicket();
        t4.printTicket();
    }
}