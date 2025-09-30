package model.transports;

public class Taxi extends Transport {

    private boolean isAvailable;

    public Taxi(int id, int routeNumber, int capacity, boolean isAvailable) {
        super(id, routeNumber, capacity);
        this.isAvailable = isAvailable;
    }

    @Override
    public void displayInfo() {
        System.out.println("Taxi: " + isAvailable + " id " + id);
    }

    @Override
    public void move() {
        System.out.println("Taxi moved");
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }
}
