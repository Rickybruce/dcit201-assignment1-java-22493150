// Name: Ricky Bruce Amissah | Student ID: 22493150 | Question 3: Polymorphism
public class Intern extends Employee{
    private static final double STIPEND = 1200.0;

    public Intern(String name, String staffId) {
        super(name, staffId, STIPEND);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
