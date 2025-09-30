package model.transports;

import model.user.Passenger;
import service.PassengerCarrier;

public abstract class Transport implements PassengerCarrier{
    protected final int maxCapacity;
    protected int id;
    protected int routeNumber;
    protected int currentCapacity;


    public Transport(int id, int routeNumber, int maxCapacity) {
        this.id = id;
        this.routeNumber = routeNumber;
        this.maxCapacity = maxCapacity;
        currentCapacity = 0;
    }

    public void move(){
        System.out.println();
    }
    public abstract void displayInfo();

    @Override
    public void boardPassenger(Passenger p) {
        if (currentCapacity > maxCapacity) {
            currentCapacity++;
        }
    }

    @Override
    public void disembarkPassenger(Passenger p) {
        if (currentCapacity > 0) {
            currentCapacity--;
        }
    }

    public void getCapacity(){
        System.out.println();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getRouteNumber() {
        return routeNumber;
    }

    public void setRouteNumber(int routeNumber) {
        this.routeNumber = routeNumber;
    }
}
