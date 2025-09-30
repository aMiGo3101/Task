package model.user;

public class Passenger extends Person{
   private int ticketNumber;

    public Passenger(String name, int id,int ticketNumber) {
        super(name, id);
        this.ticketNumber = ticketNumber;
    }
    public boolean haveTicket(){
        return ticketNumber > 0;
    }
    public void removeTicket(){
        ticketNumber = 0;
    }

    @Override
    public void displayInfo() {
        System.out.println("Passenger " + name + " id " + id + " ticketNumber " + ticketNumber  );
    }
}
