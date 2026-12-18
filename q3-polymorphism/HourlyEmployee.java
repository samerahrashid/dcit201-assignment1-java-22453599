// Name: Samerah Rashid
// Student ID: 22453599
// Question 3: Polymorphism (Staff Payroll)

public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private int hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, int hoursWorked) {
        super(name, staffId, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public int getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        if (hoursWorked <= 160) {
            return hoursWorked * hourlyRate;
        } else {
            int extraHours = hoursWorked - 160;
            return (160 * hourlyRate) + (extraHours * hourlyRate * 1.5);
        }
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}
