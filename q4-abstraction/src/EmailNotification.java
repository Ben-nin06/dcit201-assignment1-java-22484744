// Name: BENJAMIN BENNIN
// Student ID: 22484744
// Question: 4 - Abstraction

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
        String email = getRecipient();
        int atPosition = email.indexOf('@');
        int dotPosition = email.indexOf('.', atPosition + 1);

        return atPosition > 0 && dotPosition > atPosition + 1
                && dotPosition < email.length() - 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        if (!isValidRecipient()) {
            return "Cannot schedule Email: Invalid recipient";
        }

        return "Email scheduled for " + dateTime;
    }
}