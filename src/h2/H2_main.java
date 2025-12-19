package h2;

import java.util.ArrayList;

public class H2_main {

    public static void main(String[] args) {

        Bus busA = new Bus();
        Bus busB = new Bus();

        Passenger anna = new Passenger("Anna", 2, true);
        Passenger ben = new Passenger("Ben", 3, true);
        Passenger clara = new Passenger("Clara", 1, false);
        Passenger david = new Passenger("David", 2, true);

        busA.enterBus(anna);
        busA.enterBus(ben);
        busA.enterBus(clara);

        ArrayList<Passenger> removed = busA.findPassengersWithoutTickets();
        System.out.println("Passagiere ohne Ticket wurden entfernt:");
        for (Passenger p : removed) {
            System.out.println(p.name);
        }

        System.out.println("Haltestelle 1:");
        busA.nextStop(new Passenger[]{david});

        System.out.println("Passagiere im Bus A nach nextStop:");
        for (Passenger p : busA.passengers) {
            System.out.println(p.name + " (visited: " + p.visited + ")");
        }

        busA.transferPassengers(busB, new String[]{"Anna", "Clara"});

        System.out.println("Bus A nach Transfer:");
        for (Passenger p : busA.passengers) {
            System.out.println(p.name);
        }

        System.out.println("Bus B nach Transfer:");
        for (Passenger p : busB.passengers) {
            System.out.println(p.name);
        }
    }
}

