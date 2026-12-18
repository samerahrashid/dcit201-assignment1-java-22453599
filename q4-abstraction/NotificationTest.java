// Name: Samerah Rashid
// Student ID: 22453599
// Question 4: Abstraction (Student Notification Service)

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSms = "Reminder: Your DCIT 201 Programming I assignment is due this Friday. "
                + "Please make sure you test all four questions thoroughly, push your code to GitHub, "
                + "and upload the ZIP file to Sakai before the deadline.";

        service.add(new SmsNotification("0241234567", longSms));
        service.add(new EmailNotification("student@ug.edu.gh", "Welcome to DCIT 201! Classes start Monday."));
        service.add(new PushNotification("tok_abc123456789", "New grade posted for Quiz 1."));
        service.add(new SmsNotification("12345", "This should fail because phone is invalid."));

        System.out.println("--- Sending All Notifications ---");
        double totalCost = service.sendAll();
        System.out.printf("Total Cost: GHS %.2f%n", totalCost);

        System.out.println("\n--- Scheduling Valid Notifications ---");
        service.scheduleAll("2026-09-15 09:00");
    }
}
