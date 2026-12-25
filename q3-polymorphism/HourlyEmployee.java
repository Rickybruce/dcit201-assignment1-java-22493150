// Name: Ricky Bruce Amissah | Student ID: 22493150 | Question 3: Polymorphism
public class HourlyEmployee extends Employee{
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double monthlySalary, double hourlyRate, double hoursWorked) {
        super(name, staffId, monthlySalary);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }
    @Override
    public String getRole() {
        return "Hourly";
    }
    @Override
    public double calculatePay() {
        if (hoursWorked<=160){
            return hourlyRate*hoursWorked;
        }else{
            double extraHours = hoursWorked-160;
            return (160*hourlyRate)+(1.5*hourlyRate*extraHours);
        }
    }

    public double getHoursWorked() {
        return hoursWorked;
    }
}
