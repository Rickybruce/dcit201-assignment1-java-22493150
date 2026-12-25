// Name: Ricky Bruce Amissah | Student ID: 22493150 | Question 3: Polymorphism
public class Payroll {
    public static double totalPayroll(Employee[] staff){
       double total = 0;
       for(Employee e : staff){
           total+=e.calculatePay();
       }
       return total;
    }
    public static double calculateBonus(Employee e){
        return 0.1*e.calculatePay();
    }
    public static double calculateBonus(Employee e,double percent){
        return percent/100 *e.calculatePay();
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return h.getName() + " worked " + h.getHoursWorked() + " hours.";
        } else if (e instanceof CommissionEmployee c) {
            return String.format("%s sold GHS %.2f.", c.getName(), c.getSalesTotal());
        } else {
            return e.getName() + " is on a fixed amount.";
        }
    }
}
