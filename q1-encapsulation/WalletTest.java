// Name: Ricky Bruce Amissah | Student ID: 22493150 | Question 1: Encapsulation
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet account1 = new MoMoWallet("Ricky Bruce Amissah", "0508800191", "9090");
        MoMoWallet account2 = new MoMoWallet("Shanyce Tersiki", "0204820804", "2389");

        account1.deposit(30000);

        account1.deposit(-900);

        account1.withdraw(400, "9999");
        account1.withdraw(400, "9090");

        account1.transfer(account2, 3000,"9090");

        account1.transfer(account2, 9000000, "9090");

        account1.withdraw(2001, "9090");

        account1.withdraw(40000, "9090");

        System.out.println(
                "PIN changed: " + account1.changePin("9090", "2020")
        );


        System.out.println(
                "Invalid PIN change: " + account1.changePin("9090", "123")
        );

        account1.changePin("9090" , "2020");

        try {
            MoMoWallet account3 = new MoMoWallet("Joana Amissah", "232323230","2026");
        } catch (Exception e) {
            System.out.println("Error Message: "+ e.getMessage());
        }

        System.out.println(account1);
        System.out.println(account2);
    }
}
