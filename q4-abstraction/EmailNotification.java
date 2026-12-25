// Name: Ricky Bruce Amissah | Student ID: 22493150 | Question 4: Abstraction
public class EmailNotification extends Notification implements Schedulable{
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }
    @Override
    public boolean isValidRecipient(){
        int atIndex = getRecipient().indexOf('@');
        return atIndex >= 0 && getRecipient().indexOf('.', atIndex + 1) > atIndex;
    }
    @Override
    public String getChannel(){
        return "Email";
    }
    @Override
    public  double getCost(){
        return 0.0;
    }
    @Override
    public String schedule(String dateTime) {
        if (!isValidRecipient()) {
            return "Cannot schedule Email: invalid recipient (" + getRecipient() + ")";
        }
        return String.format("Email to %s scheduled for %s", getRecipient(), dateTime);
    }
}
