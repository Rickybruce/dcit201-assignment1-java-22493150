// Name: Ricky Bruce Amissah | Student ID: 22493150 | Question 2: Inheritance
public class Taxi extends Vehicle{
    private boolean airConditioned;
    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km){
        if(airConditioned){
            return 1.2*(baseFare + RATE_PER_KM *km);
        }else{
            return (baseFare + RATE_PER_KM *km);
        }
    }

    @Override
    public String getDetails(){
        return super.getDetails()+ " | Has an Air condition: "+airConditioned;
    }
}
