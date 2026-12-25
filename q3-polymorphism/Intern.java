// Name: Ricky Bruce Amissah | Student ID: 22493150 | Question 3: Polymorphism
public class Intern extends Employee{
    private int stipend=1200;

    public Intern(String name, String staffId) {
        super(name, staffId, 1200);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
