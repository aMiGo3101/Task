package model.transports;

public class Tram extends Transport {
    private int trackLength;

    public Tram(int id, int routeNumber, int capacity, int trackLength) {
        super(id, routeNumber, capacity);
        this.trackLength = trackLength;
    }

    public int getTrackLength() {
        return trackLength;
    }

    public void setTrackLength(int trackLength) {
        this.trackLength = trackLength;
    }

    @Override
    public void displayInfo() {
        System.out.println("Tram" + " track length " + trackLength);
    }
    @Override
    public void move() {
        System.out.println("Tram moved");

    }
}

