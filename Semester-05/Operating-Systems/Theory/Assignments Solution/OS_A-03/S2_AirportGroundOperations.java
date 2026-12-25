import java.util.*;

public class S2_AirportGroundOperations {
    enum Status { FREE, RESERVED, OCCUPIED, CLEANING }

    static class Gate {
        final String id;
        Status status = Status.FREE;
        int flightId = -1;
        boolean deboarded, refueled;
        Gate(String id) { this.id = id; }
    }

    static class Airport {
        private final Gate[] gates = new Gate[20];

        Airport() {
            for (int i = 0; i < gates.length; i++)
                gates[i] = new Gate("G" + (i + 1));
        }

        synchronized Gate reserveGate(int flightId) throws InterruptedException {
            while (true) {
                for (Gate gate : gates) {
                    if (gate.status == Status.FREE) {
                        gate.status = Status.RESERVED;
                        gate.flightId = flightId;
                        System.out.printf("Flight-%03d reserved %s%n", flightId, gate.id);
                        return gate;
                    }
                }
                System.out.printf("Flight-%03d waiting: all gates are busy.%n", flightId);
                wait();
            }
        }

        synchronized void occupy(Gate gate) {
            gate.status = Status.OCCUPIED;
            System.out.printf("Flight-%03d is now OCCUPIED at %s.%n",
                    gate.flightId, gate.id);
        }

        synchronized void updateCrew(Gate gate, boolean deboarded, boolean refueled) {
            gate.deboarded = deboarded;
            gate.refueled = refueled;
        }

        synchronized void release(Gate gate, boolean cancelled) throws InterruptedException {
            if (cancelled) {
                System.out.printf("Flight-%03d cancelled/diverted; releasing %s.%n",
                        gate.flightId, gate.id);
            } else {
                gate.status = Status.CLEANING;
                System.out.printf("%s is CLEANING after Flight-%03d.%n",
                        gate.id, gate.flightId);
            }
            gate.deboarded = false;
            gate.refueled = false;
            Thread.sleep(100);
            gate.status = Status.FREE;
            gate.flightId = -1;
            System.out.printf("%s is FREE.%n", gate.id);
            notifyAll();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Airport airport = new Airport();
        Thread[] flights = new Thread[100];

        for (int i = 0; i < flights.length; i++) {
            final int flightId = i + 1;
            flights[i] = new Thread(() -> {
                Random random = new Random();
                Gate gate = null;
                try {
                    if (random.nextInt(100) < 5) {
                        System.out.printf("Flight-%03d cancelled before arrival.%n", flightId);
                        return;
                    }
                    gate = airport.reserveGate(flightId);
                    if (random.nextInt(100) < 5) {
                        airport.release(gate, true);
                        return;
                    }
                    airport.occupy(gate);
                    Thread.sleep((random.nextInt(51) + 10) * 10L);
                    airport.updateCrew(gate, true, false);
                    System.out.printf("Flight-%03d: passengers deboarded.%n", flightId);

                    Thread.sleep((random.nextInt(51) + 10) * 10L);
                    airport.updateCrew(gate, true, true);
                    System.out.printf("Flight-%03d: refueling completed.%n", flightId);

                    airport.release(gate, false);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    if (gate != null) {
                        try { airport.release(gate, true); }
                        catch (InterruptedException ignored) { Thread.currentThread().interrupt(); }
                    }
                }
            }, "Flight-" + flightId);
            flights[i].start();
        }

        for (Thread flight : flights) flight.join();
        System.out.println("Airport ground-operations simulation finished.");
    }
}
