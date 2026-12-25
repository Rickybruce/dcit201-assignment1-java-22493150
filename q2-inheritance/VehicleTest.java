// Name: Ricky Bruce Amissah | Student ID: 22493150 | Question 2: Inheritance
public class VehicleTest {
    public static void main(String[] args) {

        Trotro vec1 = new Trotro("101",20,25.30,"Kasoa");
        Taxi vec2 = new Taxi("102",50, true);
        IntercityBus vec3= new IntercityBus("103",8,80.99,"Benz");
        VipBus vec4 = new VipBus("105", 2,100,"Cadilac",false);

        Vehicle[] vehicles = {vec1, vec2, vec3, vec4};

        for(Vehicle v : vehicles){
            System.out.println(v.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", v.calculateFare(20));
        }
    }
}
