// Name: Ricky Bruce Amissah | Student ID: 22493150 | Question 4: Abstraction
public class PushNotification extends Notification{
    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }
    @Override
    public boolean isValidRecipient() {
        String token = getRecipient();
        return token != null && token.startsWith("tok_") && token.length() >= 12;
    }

    @Override
    public  String getChannel(){
        return "Push Notification";
    }
    @Override
    public  double getCost(){
        return 0.0;
    }

}
