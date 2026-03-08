package ui;
import api.HotelResource;
import java.text.SimpleDateFormat;
import java.util.*;
import model.*;

public class MainMenu {
    private static HotelResource hotelResource = HotelResource.getInstance();
    private static Scanner scanner = new Scanner(System.in);
    public static void mainMenu(){
        while(true){
            System.out.println("\nMain Menu");
            System.out.println("1. Find and reserve a room");
            System.out.println("2. See my reservations");
            System.out.println("3. Create an account");
            System.out.println("4. Admin");
            System.out.println("5. Exit");
            System.out.println("Please select a number for the menu option");

            if(!scanner.hasNextInt()){
                System.out.println("Error: Invalid input");
                scanner.next();
                continue;
            }
            int choice = scanner.nextInt();

            switch(choice){

                case 1:
                    findAndReserveRoom();
                    break;

                case 2:
                    seeReservations();
                    break;

                case 3:
                    createAccount();
                    break;

                case 4:
                    AdminMenu.adminMenu();
                    break;

                case 5:
                    System.out.println("Exit");
                    System.exit(0);

                default:
                    System.out.println("Error: Invalid input");
            }
        }
    }
    private static void createAccount(){

        try{

            System.out.println("Enter email:");
            String email = scanner.next();

            System.out.println("First name:");
            String firstName = scanner.next();

            System.out.println("Last name:");
            String lastName = scanner.next();

            hotelResource.createACustomer(email,firstName,lastName);

            System.out.println("Account created.");

        }catch(Exception e){
            System.out.println("Invalid input.");
        }
    }
    private static void seeReservations(){

        System.out.println("Enter email:");
        String email = scanner.next();

        Collection<Reservation> reservations =
                hotelResource.getCustomersReservations(email);

        if(reservations == null || reservations.isEmpty()){
            System.out.println("No reservations found.");
            return;
        }

        for(Reservation r : reservations){
            System.out.println(r);
        }
    }
    private static void findAndReserveRoom(){
        try{

            System.out.println("Enter check-in date (dd/MM/yyyy):");
            String checkIn = scanner.next();

            System.out.println("Enter check-out date (dd/MM/yyyy):");
            String checkOut = scanner.next();

            SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
            format.setLenient(false);

            Date checkInDate = format.parse(checkIn);
            Date checkOutDate = format.parse(checkOut);

            Calendar cal = Calendar.getInstance();
            cal.set(Calendar.HOUR_OF_DAY,0);
            cal.set(Calendar.MINUTE,0);
            cal.set(Calendar.SECOND,0);
            cal.set(Calendar.MILLISECOND,0);

            Date today = cal.getTime();

            if(checkInDate.before(today)){
                System.out.println("Invalid input.");
                return;
            }

            if(!checkOutDate.after(checkInDate)){
                System.out.println("Invalid input.");
                return;
            }

            Collection<IRoom> rooms =
                    hotelResource.findARoom(checkInDate,checkOutDate);

            // ---------- Recommended search ----------
            if(rooms == null || rooms.isEmpty()){

                System.out.println("No rooms available.");
                System.out.println("Searching recommended dates...");

                Calendar newDates = Calendar.getInstance();

                newDates.setTime(checkInDate);
                newDates.add(Calendar.DATE,7);
                Date newCheckIn = newDates.getTime();

                newDates.setTime(checkOutDate);
                newDates.add(Calendar.DATE,7);
                Date newCheckOut = newDates.getTime();

                System.out.println("Check-in: "+format.format(newCheckIn));
                System.out.println("Check-out: "+format.format(newCheckOut));

                rooms = hotelResource.findARoom(newCheckIn,newCheckOut);

                if(rooms == null || rooms.isEmpty()){
                    System.out.println("No recommended rooms available.");
                    return;
                }

                checkInDate = newCheckIn;
                checkOutDate = newCheckOut;
            }
            //-----------------------------------------

            for(IRoom room : rooms){
                System.out.println(room);
            }

            System.out.println("Would you like to reserve a room? (y/n)");
            String answer = scanner.next();

            if(!answer.equalsIgnoreCase("y")){
                return;
            }
            System.out.println("Do you have an account with us? (y/n)");
            String hasAccount = scanner.next();

            if(hasAccount.equalsIgnoreCase("n")){
                createAccount();
            }
            System.out.println("Enter your email:");
            String email = scanner.next();

            Customer customer = hotelResource.getCustomer(email);

            if(customer == null){
                System.out.println("Customer not found. Please create account first.");
                return;
            }
            System.out.println("Enter room number:");
            String roomNumber = scanner.next();

            IRoom room = hotelResource.getRoom(roomNumber);

            if(room == null){
                System.out.println("Invalid room number.");
                return;
            }

            try{

                Reservation reservation =
                        hotelResource.bookARoom(email,room,checkInDate,checkOutDate);

                System.out.println("Reservation created:");
                System.out.println(reservation);

            }catch(Exception e){
                System.out.println("Room already booked for these dates.");
            }

        }catch(Exception e){
            System.out.println("Invalid input.");
        }
    }
}