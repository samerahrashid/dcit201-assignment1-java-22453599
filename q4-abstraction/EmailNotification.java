// Name: Samerah Rashid
// Student ID: 22453599
// Question 4: Abstraction (Student Notification Service)

public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        if (r == null) {
            return false;
        }
        int atIndex = r.indexOf('@');
        if (atIndex <= 0) {
            return false;
        }
        int dotIndex = r.indexOf('.', atIndex);
        return dotIndex > atIndex + 1 && dotIndex < r.length() - 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Scheduled Email to " + getRecipient() + " at " + dateTime;
    }
}
