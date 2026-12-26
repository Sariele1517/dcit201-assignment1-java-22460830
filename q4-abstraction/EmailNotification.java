// Name: Sarah Donkoh | Student ID: 22460830 | Question: Q4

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
        if (getRecipient() == null) {
            return false;
        }
        int atIndex = getRecipient().indexOf('@');
        if (atIndex < 0) {
            return false;
        }
        return getRecipient().indexOf('.', atIndex) > atIndex;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Scheduled Email to " + getRecipient() + " for " + dateTime;
    }
}
