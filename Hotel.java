package hotel;
import java.util.Scanner;
public class Hotel {
public static void main(String[] args) {

    Scanner input = new Scanner(System.in);

    int availableRooms = 10;
    int roomCapacity = 2;

    System.out.println("Welcome to Our Hotel");
    System.out.println("Available Rooms: " + availableRooms);

    System.out.print("Enter number of guests: ");
    int guests = input.nextInt();

    System.out.print("Enter number of rooms: ");
    int rooms = input.nextInt();

    if (guests <= 0 || rooms <= 0) {
        System.out.println("Invalid input!");

    } else if (rooms > availableRooms) {
        System.out.println("Sorry, not enough rooms available.");

    } else if (guests > rooms * roomCapacity) {
        System.out.println("The rooms are not enough for all guests.");

    } else {
        availableRooms = availableRooms - rooms;
        System.out.println("Booking Confirmed");
        System.out.println("Guests: " + guests);
        System.out.println("Booked Rooms: " + rooms);
        System.out.println("Remaining Rooms: " + availableRooms);
    }

    input.close();
}
}