class ParkingSpot {

    String licensePlate;
    long entryTime;
    String status; // EMPTY, OCCUPIED, DELETED

    ParkingSpot() {
        status = "EMPTY";
    }
}

public class ParkingLotSystem {

    static final int SIZE = 500;
    static ParkingSpot[] table = new ParkingSpot[SIZE];

    static int totalProbes = 0;
    static int parkedVehicles = 0;

    static {
        for (int i = 0; i < SIZE; i++) {
            table[i] = new ParkingSpot();
        }
    }

    // Hash function
    static int hash(String plate) {
        return Math.abs(plate.hashCode()) % SIZE;
    }

    // Park vehicle
    public static void parkVehicle(String plate) {

        int index = hash(plate);
        int probes = 0;

        while (!table[index].status.equals("EMPTY")) {

            index = (index + 1) % SIZE; // Linear probing
            probes++;
        }

        table[index].licensePlate = plate;
        table[index].entryTime = System.currentTimeMillis();
        table[index].status = "OCCUPIED";

        totalProbes += probes;
        parkedVehicles++;

        System.out.println("Vehicle " + plate +
                " assigned spot #" + index +
                " (" + probes + " probes)");
    }

    // Exit vehicle
    public static void exitVehicle(String plate) {

        int index = hash(plate);

        while (!table[index].status.equals("EMPTY")) {

            if (table[index].status.equals("OCCUPIED") &&
                    table[index].licensePlate.equals(plate)) {

                long exitTime = System.currentTimeMillis();
                long duration = (exitTime - table[index].entryTime) / 1000;

                double fee = duration * 0.05; // simple billing

                table[index].status = "DELETED";
                parkedVehicles--;

                System.out.println("Vehicle " + plate +
                        " exited from spot #" + index +
                        ", Duration: " + duration + " seconds" +
                        ", Fee: $" + fee);

                return;
            }

            index = (index + 1) % SIZE;
        }

        System.out.println("Vehicle not found");
    }

    // Parking statistics
    public static void getStatistics() {

        double occupancy = (parkedVehicles * 100.0) / SIZE;
        double avgProbes = parkedVehicles == 0 ? 0 :
                (double) totalProbes / parkedVehicles;

        System.out.println("\nParking Statistics:");
        System.out.println("Occupancy: " + occupancy + "%");
        System.out.println("Average Probes: " + avgProbes);
    }

    public static void main(String[] args) {

        parkVehicle("ABC-1234");
        parkVehicle("ABC-1235");
        parkVehicle("XYZ-9999");

        exitVehicle("ABC-1234");

        getStatistics();
    }
}