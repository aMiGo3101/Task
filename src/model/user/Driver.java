package model.user;

import model.transports.Transport;

public class Driver extends Person{
    public Driver(String name, int id) {
        super(name, id);
    }

    public void drive(Transport t){
        System.out.println("Drive" + t.getClass().getSimpleName());
    }

    @Override
    public void displayInfo() {
        System.out.println("id " + id +  " Name "  + name);
    }
}
