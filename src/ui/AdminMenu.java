package ui;
import api.AdminResource;
import java.util.*;
import model.*;
public class AdminMenu {

    private static AdminResource adminResource = AdminResource.getInstance();
    private static Scanner scanner = new Scanner(System.in);
    public static void adminMenu(){
        while(true){
            System.out.println("\nAdmin Menu");
            System.out.println("1. See all Customers");
            System.out.println("2. See all Rooms");
            System.out.println("3. See all Reservations");
            System.out.println("4. Add a Room");
            System.out.println("5. Add Test Data");
            System.out.println("6. Back to Main Menu");
            System.out.println("Please select a number for the menu option");
            if(!scanner.hasNextInt()){
                System.out.println("Error: Invalid input");
                scanner.next();
                continue;
            }
            int choice = scanner.nextInt();
            switch(choice){

                case 1:
                    for(Customer c : adminResource.getAllCustomers()){
                        System.out.println(c);
                    }
                    break;

                case 2:
                    for(IRoom r : adminResource.getAllRooms()){
                        System.out.println(r);
                    }
                    break;

                case 3:
                    adminResource.displayAllReservations();
                    break;

                case 4:
                    addRoom();
                    break;

                case 5:
                    addTestData();
                    break;

                case 6:
                    return;

                default:
                    System.out.println("Error: Invalid input");
            }
        }
    }

    private static void addRoom(){

        boolean addAnother = true;

        scanner.nextLine(); // clear buffer after nextInt()

        while(addAnother){

            System.out.println("Enter room number:");
            String roomNumber = scanner.nextLine().trim();

            if(roomNumber.isEmpty()){
                System.out.println("Invalid input.");
                continue;
            }

            // Check duplicate room number
            boolean duplicate = false;

            for(IRoom r : adminResource.getAllRooms()){
                if(r.getRoomNumber().equals(roomNumber)){
                    duplicate = true;
                    break;
                }
            }

            if(duplicate){
                System.out.println("Room number must be unique.");
                continue;
            }

            System.out.println("Enter price per night:");

            if(!scanner.hasNextDouble()){
                System.out.println("Invalid input.");
                scanner.next();
                continue;
            }

            double price = scanner.nextDouble();

            if(price < 0){
                System.out.println("Invalid input.");
                continue;
            }

            System.out.println("Enter room type: 1 for single bed, 2 for double bed");

            if(!scanner.hasNextInt()){
                System.out.println("Invalid input.");
                scanner.next();
                continue;
            }

            int type = scanner.nextInt();
            if(type != 1 && type != 2){
                System.out.println("Invalid input.");
                continue;
            }
            RoomType roomType = (type == 1) ? RoomType.SINGLE : RoomType.DOUBLE;
            IRoom room;
            if(price == 0){
                room = new FreeRoom(roomNumber, roomType);
                List<IRoom> rooms = new ArrayList<>();
                rooms.add(room);
                adminResource.addRoom(rooms);
                System.out.println("Free room added successfully.");
           }
            else{

                room = new Room(roomNumber, price, roomType);
                List<IRoom> rooms = new ArrayList<>();
                rooms.add(room);
                adminResource.addRoom(rooms);
                System.out.println("Room added successfully.");
            }        

            scanner.nextLine(); // clear buffer
            while(true){
                System.out.println("Would you like to add another room y/n");
                String answer = scanner.nextLine();
                if(answer.equalsIgnoreCase("y")){
                    break;
                }
                else if(answer.equalsIgnoreCase("n")){
                    addAnother = false;
                    break;
                }
                else{
                    System.out.println("Please enter Y (Yes) or N (No)");
                }
            }
        }
    }

    private static void addTestData(){

        List<IRoom> rooms = new ArrayList<>();

        rooms.add(new Room("100",135.0,RoomType.SINGLE));
        rooms.add(new Room("101",150.0,RoomType.DOUBLE));
        rooms.add(new FreeRoom("102",RoomType.SINGLE));

        adminResource.addRoom(rooms);

        System.out.println("Test data added.");
    }
}