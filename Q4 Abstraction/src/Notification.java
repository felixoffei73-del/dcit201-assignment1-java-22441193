//Student Name: Felix Offei
//Student ID: 22441193
//Question Num3: Abstraction

public abstract class Notification {

    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    public final String send() {
        if (!isValidRecipient()) {
            return "Failed: Invalid recipient for " + getChannel();
        }

        String preview;

        if (message.length() > 30) {
            preview = message.substring(0, 30) + "...";
        } else {
            preview = message;
        }

        return "Channel: " + getChannel()
                + " | Recipient: " + recipient
                + " | Message: " + preview
                + " | Cost: GHS " + String.format("%.2f", getCost());
    }
}

