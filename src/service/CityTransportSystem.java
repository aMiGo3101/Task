package service;

import model.transports.Transport;
import model.user.Driver;
import model.user.Passenger;

import java.util.ArrayList;
import java.util.List;

public class CityTransportSystem {
    private final List<Transport> transports = new ArrayList<>();
    private final List<Driver> drivers = new ArrayList<>();
    private final List<Passenger> persons = new ArrayList<>();

    public void addTransport(Transport transport){
        if (!transports.contains(transport)  ) {
            transports.add(transport);
        }
    }
    public void removeTransport(Transport transport){
            transports.remove(transport);
    }


    public void addDriver(Driver driver){
        if (!drivers.contains(driver)) {
            drivers.add(driver);
        }
    }
    public void removeDriver(Driver driver){
            drivers.remove(driver);
    }


    public void addPassenger(Passenger person){
        if (!persons.contains(person)) {
            persons.add(person);
        }
    }
    public void removePassenger(Passenger person){
            persons.remove(person);

    }


    public void boardingPassenger(Passenger passenger, Transport transport){
        if (passenger.haveTicket()) {
            addPassenger(passenger);
            transport.boardPassenger(passenger);
        }
    }

    public void disembarking(Passenger passenger, Transport transport){
        removePassenger(passenger);
        transport.disembarkPassenger(passenger);
        passenger.removeTicket();
    }

    public void displayInfo(){
        System.out.println("\nTransport\n");
       transports.forEach(Transport::displayInfo);
        System.out.println("\nDriver\n");
       drivers.forEach(Driver::displayInfo);
        System.out.println("\nPassenger\n");
       persons.forEach(Passenger::displayInfo);
    }
}
