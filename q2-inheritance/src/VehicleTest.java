// Name: BENJAMIN BENNIN
// Student ID: 22484744
// Question: 2 - Inheritance

public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {
                new Trotro("GR-6521-24", 13, 7.00, "Senya-Beraku"),
                new Taxi("GR-7803-25", 20.00, true),
                new IntercityBus("GT-1234-26", 48, 35.00, "VIP Transport"),
                new VipBus("GT-5678-26", 50, 60.00, "STC", true)
        };

        double distance = 20;

        System.out.println("TRANSPORT FARE SYSTEM");
        System.out.println("Journey Distance: " + distance + " km");
        System.out.println();

        for (Vehicle vehicle : vehicles) {

            System.out.println(vehicle.getDetails());

            System.out.printf("Fare: GHS %.2f%n",
                    vehicle.calculateFare(distance));

        }
    }
}