// Name: Ricky Bruce Amissah | Student ID: 22493150 | Question 4: Abstraction
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0538123863","Hey, how you doing.It has been a long year.What was your expereince so far"));
        service.add(new EmailNotification("rickybruce@gmail.com","Broo, What is going on at yourside. I know we haven't been in touch often.But out of site dowsn't mean out of mind"));
        service.add(new PushNotification("tok_abc123456789", "New grade posted on Sakai for DCIT 201."));

        String longSms = "Important notice from the Department of Computer Science: "
                + "All Level 200 students are reminded that the DCIT 201 Assignment 1 ZIP file "
                + "must be uploaded to Sakai before the deadline. Please verify your GitHub repo is public.";
        service.add(new SmsNotification("0509876543", longSms));

        service.add(new EmailNotification("maameama.gmail@com", "I miss you soo much"));

        double totalCost = service.sendAll();
        System.out.printf("Total Cost (valid notifications only): GHS %.2f%n", totalCost);

        service.scheduleAll("2026-12-28 09:00");
    }
}
