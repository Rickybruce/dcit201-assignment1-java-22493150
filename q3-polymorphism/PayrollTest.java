// Name: Ricky Bruce Amissah | Student ID: 22493150 | Question 3: Polymorphism
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("James Duah", "S001", 4000.0),
                new HourlyEmployee("Bright Amissah", "S002", 1300, 80,150),
                new CommissionEmployee("Ricky Bruce", "S003", 2000.0, 6000,0.155),
                new Intern("Ruth Amissah", "S004")
        };

        for(Employee e :staff){
            System.out.println(e);
        }
        double total = Payroll.totalPayroll(staff);
        System.out.printf("Total Payroll: GHS %.2f%n", total);

        Employee empl2 = staff[1];

        System.out.println("Default bonus for Mr. Bright: "+Payroll.calculateBonus(empl2));
        System.out.println("20% bonus for Mr. Bright: "+Payroll.calculateBonus(empl2,20));


        for(Employee e :staff){
            System.out.println( Payroll.describe(e));
        }
    }
}
