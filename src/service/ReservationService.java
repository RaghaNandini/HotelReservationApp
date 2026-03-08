package service;
import java.util.*;
import model.*;

public class ReservationService {

    private static ReservationService instance;

    private Map<String, IRoom> rooms = new HashMap<>();
    private List<Reservation> reservations = new ArrayList<>();

    private ReservationService(){}

    public static ReservationService getInstance(){
        if(instance == null){
            instance = new ReservationService();
        }
        return instance;
    }

    public boolean addRoom(IRoom room){
        if(rooms.containsKey(room.getRoomNumber())){
            return false;
        }
        rooms.put(room.getRoomNumber(),room);
        return true;
    }

    public IRoom getARoom(String roomId){
        return rooms.get(roomId);
    }

    public Collection<IRoom> getAllRooms(){
        return rooms.values();
    }

    public Collection<IRoom> findRooms(Date checkInDate, Date checkOutDate){

        List<IRoom> availableRooms = new ArrayList<>(rooms.values());

        for(Reservation reservation : reservations){

            if(reservation.getCheckInDate().before(checkOutDate)
            && reservation.getCheckOutDate().after(checkInDate)){

                availableRooms.remove(reservation.getRoom());
            }
        }

        return availableRooms;
    }

    public Reservation reserveARoom(Customer customer, IRoom room,
                                Date checkInDate, Date checkOutDate){

    if(customer == null || room == null){
        throw new IllegalArgumentException("Invalid input.");
    }

    for(Reservation reservation : reservations){

        if(reservation.getRoom().equals(room)
        && reservation.getCheckInDate().before(checkOutDate)
        && reservation.getCheckOutDate().after(checkInDate)){

            throw new IllegalArgumentException("Invalid input.");
        }
    }

    Reservation newReservation =
            new Reservation(customer,room,checkInDate,checkOutDate);

    reservations.add(newReservation);

    return newReservation;
}

    public Collection<Reservation> getCustomersReservation(Customer customer){

        List<Reservation> result = new ArrayList<>();

        for(Reservation reservation : reservations){

            if(reservation.getCustomer().equals(customer)){
                result.add(reservation);
            }
        }

        return result;
    }

    public void printAllReservation(){

        for(Reservation reservation : reservations){
            System.out.println(reservation);
        }
    }
}
