// Name: Samerah Rashid
// Student ID: 22453599
// Question 2: Inheritance (Transport Fares)

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = new Vehicle[4];
        vehicles[0] = new Trotro("GR-1234-24", 15, 5.0, "Madina - Circle");
        vehicles[1] = new Taxi("GW-5678-23", 10.0, true);
        vehicles[2] = new IntercityBus("AS-9012-22", 45, 25.0, "STC");
        vehicles[3] = new VipBus("GE-3456-24", 35, 30.0, "VIP Jeoun", true);

        double distance = 20.0;
        for (int i = 0; i < vehicles.length; i++) {
            System.out.println(vehicles[i].getDetails());
            System.out.printf("Fare for %.0f km: GHS %.2f%n%n", distance, vehicles[i].calculateFare(distance));
        }
    }
}
