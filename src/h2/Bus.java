package h2;

import java.util.ArrayList;

public class Bus {

    public ArrayList<Passenger> passengers;

    public Bus() {
        passengers = new ArrayList<Passenger>();
    }

   
    public void enterBus(Passenger p) {
        passengers.add(p);
    }

    
    private void exitBus() {
        ArrayList<Passenger> toExit = new ArrayList<Passenger>();
        for (Passenger p : passengers) {
            if (p.visited == p.planned) {
                toExit.add(p);
            }
        }
        passengers.removeAll(toExit);
    }

    
    public void nextStop(Passenger[] boarding) {
        for (Passenger p : passengers) {
            p.visited++;
        }

        exitBus();

        if (boarding != null) {
            for (Passenger p : boarding) {
                enterBus(p);
            }
        }
    }

    
    public void nextStop() {
        nextStop(null);
    }

   
    public ArrayList<Passenger> findPassengersWithoutTickets() {
        ArrayList<Passenger> withoutTicket = new ArrayList<Passenger>();
        for (Passenger p : passengers) {
            if (!p.ticket) {
                withoutTicket.add(p);
            }
        }
        passengers.removeAll(withoutTicket);
        return withoutTicket;
    }

   
    public void transferPassengers(Bus otherBus, String[] passengerNames) {
        ArrayList<Passenger> toTransfer = new ArrayList<Passenger>();
        for (Passenger p : passengers) {
            for (String name : passengerNames) {
                if (p.name.equals(name)) {
                    toTransfer.add(p);
                    break;
                }
            }
        }
        passengers.removeAll(toTransfer);
        for (Passenger p : toTransfer) {
            otherBus.enterBus(p);
        }
    }
}
