// Name: Ricky Bruce Amissah | Student ID: 22493150 | Question 4: Abstraction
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
    public abstract  boolean isValidRecipient();
    public abstract double getCost();

    public final String send(){
        if(!isValidRecipient()){
            return "Message failure: invalid recipient";
        }

        String msg = getMessage();
        String preview = msg.length() > 30 ? msg.substring(0, 30) + "..." : msg;

            return String.format(
                    "Channel: %s | Recipient: %s | Message: %s | Cost: GHS %.2f",
                    getChannel(), getRecipient(), preview, getCost()
            );
    }
}
