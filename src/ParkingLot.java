public class ParkingLot {

    private Vehicle[] parkingTable;
    private int size;
    private int occupiedSpots;
    private int totalProbes;

    public ParkingLot(int size) {
        this.size = size;
        parkingTable = new Vehicle[size];
        occupiedSpots = 0;
        totalProbes = 0;
    }

    // Hash function
    private int hash(String licensePlate) {
        return Math.abs(licensePlate.hashCode()) % size;
    }

    // Park vehicle with linear probing
    public void parkVehicle(String licensePlate) {

        int index = hash(licensePlate);
        int probes = 0;

        while (parkingTable[index] != null) {
            index = (index + 1) % size;
            probes++;
        }

        parkingTable[index] = new Vehicle(licensePlate);
        occupiedSpots++;
        totalProbes += probes;

        System.out.println("Vehicle " + licensePlate +
                " parked at spot #" + index +
                " (" + probes + " probes)");
    }

    // Exit vehicle
    public void exitVehicle(String licensePlate) {

        int index = hash(licensePlate);
        int startIndex = index;

        while (parkingTable[index] != null) {

            if (parkingTable[index].licensePlate
                    .equals(licensePlate)) {

                long durationMillis =
                        System.currentTimeMillis()
                                - parkingTable[index].entryTime;

                double hours =
                        durationMillis / (1000.0 * 60 * 60);

                double fee = hours * 5.0; // $5 per hour

                parkingTable[index] = null;
                occupiedSpots--;

                System.out.println("Vehicle "
                        + licensePlate
                        + " exited from spot #" + index
                        + ". Fee: $" +
                        String.format("%.2f", fee));

                return;
            }

            index = (index + 1) % size;

            if (index == startIndex) break;
        }

        System.out.println("Vehicle not found.");
    }

    // Statistics
    public void getStatistics() {

        double occupancy =
                (occupiedSpots * 100.0) / size;

        double avgProbes =
                occupiedSpots == 0 ? 0 :
                        (double) totalProbes / occupiedSpots;

        System.out.println("\n--- Parking Statistics ---");
        System.out.println("Occupancy: "
                + String.format("%.2f", occupancy) + "%");
        System.out.println("Average Probes: "
                + String.format("%.2f", avgProbes));
    }
}
