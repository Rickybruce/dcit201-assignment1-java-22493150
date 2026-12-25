// Name: Ricky Bruce Amissah | Student ID: 22493150 | Question 1: Encapsulation
public class MoMoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance = 0;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        this.ownerName = ownerName;
        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("Phone number must be 10 digits starting with 0");
        } else {
            this.phoneNumber = phoneNumber;
        }
        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("PIN must contain exactly 4 digits");
        } else {
            this.pin = pin;
        }
    }
    public boolean deposit(double amount){
        if(amount <=0){
            System.out.println("Invalid deposit amount");
            return false;
        }else{
            balance+=amount;
            transactionCount++;
            System.out.println("Amount of "+amount+" deposited successfully\n" +
                    "Current balance is "+balance);
        }
        return true;
    }

    public boolean withdraw(double amount, String pin){
        if(pin == null || !this.pin.equals(pin) || amount <= 0 || amount > balance ){
            System.out.println("Withdrawal Unsuccessfully, verify amount and pin");
            return false;
        } else if (withdrawnToday+amount> DAILY_LIMIT) {
            System.out.println("Daily limit reached");
            return false;
        }else{
            balance-=amount;
            withdrawnToday+=amount;
            transactionCount++;
            System.out.println("Withdrawal successful current balance "+balance);
        }
        return true;
    }
    public boolean transfer(MoMoWallet receiver , double amount , String pin){
        if (receiver == null || receiver == this) {
            System.out.println("Invalid receiver");
            return false;
        }
        if (this.withdraw(amount,pin)) {
           return receiver.deposit(amount);

        }else{
            return false;
        }
    }
    public boolean changePin(String oldPin , String newPin){
        if (oldPin != null && this.pin.equals(oldPin) && newPin != null && newPin.matches("\\d{4}")){
            this.pin = newPin;
            return true;
        }
        return false;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public double getBalance() {
        return balance;
    }
    public String getMaskedPhone(){
        String markedPhone= "";
        for(int i = 0; i<phoneNumber.length();i++){
            if(i<3){
                markedPhone+=phoneNumber.charAt(i);
            } else if (i<7) {
                markedPhone+='*';
            }else{
                markedPhone+=phoneNumber.charAt(i);
            }
        }
        return markedPhone;
    }
    @Override
    public String toString() {
        return String.format("%s (%s): GHS %.2f", ownerName, getMaskedPhone(), balance);
    }
}
