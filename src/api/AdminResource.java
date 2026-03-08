package api;

import model.*;
import service.*;
import java.util.*;

public class AdminResource {

    private static AdminResource instance;

    private CustomerService customerService =
            CustomerService.getInstance();

    private ReservationService reservationService =
            ReservationService.getInstance();

    private AdminResource(){}

    public static AdminResource getInstance(){

        if(instance == null){
            instance = new AdminResource();
        }

        return instance;
    }

    public Customer getCustomer(String email){
        return customerService.getCustomer(email);
    }

    public void addRoom(List<IRoom> rooms){

        for(IRoom room: rooms){
            reservationService.addRoom(room);
        }
    }

    public Collection<IRoom> getAllRooms(){
        return reservationService.getAllRooms();
    }

    public Collection<Customer> getAllCustomers(){
        return customerService.getAllCustomers();
    }

    public void displayAllReservations(){
        reservationService.printAllReservation();
    }
}