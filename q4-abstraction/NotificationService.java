// Name: Ricky Bruce Amissah | Student ID: 22493150 | Question 4: Abstraction
import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private List<Notification> notifications = new ArrayList<>();

    public void add(Notification n){
        if(n == null){
            System.out.println("Process was unsuccessful");
            return;
        }
        notifications.add(n);
        System.out.println("Added Successfully");
    }
    public double sendAll(){
        double total = 0.0;
        for(Notification n: notifications){
            System.out.println(n.send());
            if (n.isValidRecipient()) {
                total += n.getCost();
            }
        }
        return total;
    }

    public void scheduleAll(String dateTime) {
        for (Notification n : notifications) {
            if (n.isValidRecipient() && n instanceof Schedulable s) {
                System.out.println(s.schedule(dateTime));
            }
        }
    }
}
