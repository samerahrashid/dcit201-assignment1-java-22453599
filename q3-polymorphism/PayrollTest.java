// Name: Samerah Rashid
// Student ID: 22453599
// Question 3: Polymorphism (Staff Payroll)

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = new Employee[4];
        staff[0] = new Employee("Kofi Owusu", "ST001", 4500.0);
        staff[1] = new HourlyEmployee("Abena Darko", "ST002", 25.0, 170);
        staff[2] = new CommissionEmployee("Yaw Boateng", "ST003", 2000.0, 15000.0, 0.10);
        staff[3] = new Intern("Efua Mensah", "ST004");

        System.out.println("--- Staff List ---");
        for (int i = 0; i < staff.length; i++) {
            System.out.println(staff[i]);
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.println("\n--- Bonus for " + staff[0].getName() + " ---");
        System.out.printf("Default bonus (10%%): GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("Custom bonus (15%%): GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));

        System.out.println("\n--- Staff Descriptions ---");
        for (int i = 0; i < staff.length; i++) {
            Payroll.describe(staff[i]);
        }
    }
}
