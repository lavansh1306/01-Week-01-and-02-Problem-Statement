public class ParkingLot {
    private final String[] spots = new String[500];

    public int parkVehicle(String licensePlate) {
        int hash = Math.abs(licensePlate.hashCode() % 500);
        for (int i = 0; i < 500; i++) {
            int currentSpot = (hash + i) % 500;
            if (spots[currentSpot] == null) {
                spots[currentSpot] = licensePlate;
                return currentSpot;
            }
        }
        return -1; // Full
    }
}