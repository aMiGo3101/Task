import model.transports.Bus;
import model.transports.Taxi;
import model.transports.Tram;
import model.transports.Transport;
import model.user.Driver;
import model.user.Passenger;
import service.CityTransportSystem;

public class Main {
    public static void main(String[] args) {
        Tram tram = new Tram(112,52,10,300);
        Taxi taxi = new Taxi(111,3,2,true);
        Bus bus = new Bus(13,5,5,true);

        Driver tramDriver = new Driver("Bob", 5);
        Driver taxiDriver = new Driver("Adry", 3);
        Driver busDriver = new Driver("itallo", 1);

        Passenger tramPassenger = new Passenger("Max",110,5);
        Passenger tramPassengerTwo = new Passenger("Bob",88,7);
        Passenger busPassenger = new Passenger("Mike",92,4);
        Passenger busPassengerTwo = new Passenger("Gitz",93,1);
        Passenger taxiPassenger = new Passenger("Nikola", 4,1);


        CityTransportSystem cityTransportSystem = new CityTransportSystem();
        cityTransportSystem.addTransport(tram);
        cityTransportSystem.addTransport(taxi);
        cityTransportSystem.addTransport(bus);

        cityTransportSystem.addDriver(taxiDriver);
        cityTransportSystem.addDriver(tramDriver);
        cityTransportSystem.addDriver(busDriver);


        cityTransportSystem.addPassenger(taxiPassenger);
        cityTransportSystem.addPassenger(busPassengerTwo);
        cityTransportSystem.addPassenger(tramPassengerTwo);
        cityTransportSystem.addPassenger(busPassenger);
        cityTransportSystem.addPassenger(tramPassenger);

        cityTransportSystem.displayInfo();

        cityTransportSystem.removeDriver(taxiDriver);
        cityTransportSystem.removeDriver(tramDriver);

        cityTransportSystem.removePassenger(taxiPassenger);
        cityTransportSystem.removePassenger(tramPassengerTwo);


        busDriver.drive(bus);
        busDriver.drive(tram);
        busDriver.drive(taxi);


        cityTransportSystem.removeTransport(bus);
        cityTransportSystem.removeTransport(tram);

        cityTransportSystem.displayInfo();

    }
}