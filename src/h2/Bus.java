package h2;

import java.util.ArrayList;

public class Bus {
    public ArrayList<Passenger> passengers;

    public Bus() {
        this.passengers = new ArrayList<>();
    }

    public void enterBus(Passenger p) {
        passengers.add(p);
    }

    private void exitBus() {
        for (int i = passengers.size() - 1; i >= 0; i--) {
            if (passengers.get(i).visited == passengers.get(i).planned) {
                passengers.remove(i);
            }
        }
    }

    public void nextStop(Passenger[] boarding) {
        for (Passenger p : passengers) {
            p.visited++;
        }
        exitBus();
        for (Passenger p : boarding) {
            enterBus(p);
        }
    }

    public void nextStop() {
        for (Passenger p : passengers) {
            p.visited++;
        }
        exitBus();
    }

    public ArrayList<Passenger> findPassengersWithoutTickets() {
        ArrayList<Passenger> removed = new ArrayList<>();
        for (int i = 0; i < passengers.size(); i++) {
            if (!passengers.get(i).ticket) {
                removed.add(passengers.get(i));
            }
        }
        for (Passenger p : removed) {
            passengers.remove(p);
        }
        return removed;
    }

    public void transferPassengers(Bus otherBus, String[] passengerNames) {
        for (String targetName : passengerNames) {
            for (int i = 0; i < passengers.size(); i++) {
                Passenger p = passengers.get(i);
                if (p.name.equals(targetName)) {
                    otherBus.enterBus(p);
                    passengers.remove(i);
                    break;
                }
            }
        }
    }
}