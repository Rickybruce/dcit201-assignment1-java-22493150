// Name: Ricky Bruce Amissah | Student ID: 22493150 | Question 4: Abstraction
public class SmsNotification extends Notification implements Schedulable{

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }
    @Override
    public boolean isValidRecipient(){
        if (getRecipient() == null || !getRecipient().matches("0\\d{9}")){
            return false;
        }
        return true;
    }
    @Override
    public String getChannel(){
        return "SMS";
    }
    @Override
    public  double getCost(){
        return 0.05 * Math.ceil(getMessage().length() / 160.0);
    }
    @Override
    public String schedule(String dateTime) {
        if (!isValidRecipient()) {
            return "Cannot schedule SMS: invalid recipient (" + getRecipient() + ")";
        }
        return String.format("SMS to %s scheduled for %s", getRecipient(), dateTime);
    }
}
