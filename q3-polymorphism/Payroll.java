// Name: Samerah Rashid
// Student ID: 22453599
// Question 3: Polymorphism (Staff Payroll)

public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0.0;
        for (int i = 0; i < staff.length; i++) {
            total = total + staff[i].calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100.0);
    }

    public static void describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            System.out.println(h.getName() + " worked " + h.getHoursWorked() + " hours.");
        } else if (e instanceof CommissionEmployee c) {
            System.out.printf("%s sold GHS %.2f worth of goods.%n", c.getName(), c.getSalesTotal());
        } else {
            System.out.println(e.getName() + " is on a fixed amount.");
        }
    }
}
