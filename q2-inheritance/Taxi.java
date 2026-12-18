// Name: Samerah Rashid
// Student ID: 22453599
// Question 2: Inheritance (Transport Fares)

public class Taxi extends Vehicle {
    private boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        if (airConditioned) {
            fare = fare * 1.20;
        }
        return fare;
    }

    @Override
    public String getDetails() {
        String acStatus = airConditioned ? "Yes" : "No";
        return super.getDetails() + " | A/C: " + acStatus;
    }
}
