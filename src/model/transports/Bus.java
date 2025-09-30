package model.transports;

public class Bus extends Transport {
    private final boolean isDoubleDecker;

    public Bus(int id, int routeNumber, int capacity, boolean isDoubleDecker) {
        super(id, routeNumber, capacity);
        this.isDoubleDecker = isDoubleDecker;
    }

    @Override
    public void displayInfo() {
        System.out.println("Bus: " + isDoubleDecker + " id  "
                + id + " routeNumber " + routeNumber + " current " +
                currentCapacity + " max capacity " + maxCapacity );

    }
    @Override
    public void move() {
        System.out.println("Bus moved");
    }

    public boolean isDoubleDecker() {
        return isDoubleDecker;
    }
}
