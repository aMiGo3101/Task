package service;

import model.user.Passenger;

public interface PassengerCarrier {
    void boardPassenger(Passenger p);

    void disembarkPassenger(Passenger p);


}
