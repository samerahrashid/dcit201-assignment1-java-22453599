// Name: Samerah Rashid
// Student ID: 22453599
// Question 4: Abstraction (Student Notification Service)

public class SmsNotification extends Notification implements Schedulable {
    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        if (r == null || r.length() != 10 || r.charAt(0) != '0') {
            return false;
        }
        for (int i = 0; i < r.length(); i++) {
            if (!Character.isDigit(r.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public double getCost() {
        int length = getMessage().length();
        int parts = (length + 159) / 160;
        if (parts == 0) {
            parts = 1;
        }
        return parts * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "Scheduled SMS to " + getRecipient() + " at " + dateTime;
    }
}
