// Name: Sarah Donkoh | Student ID: 22460830 | Question: Q2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.0, "Circle - Madina"),
            new Taxi("GW-4321-23", 10.0, true),
            new IntercityBus("GT-8821-22", 49, 25.0, "STC"),
            new VipBus("GE-9910-24", 35, 30.0, "VIP Jeoun", true)
        };

        for (Vehicle v : vehicles) {
            System.out.printf("%s | 20km Fare: GHS %.2f%n", v.getDetails(), v.calculateFare(20.0));
        }
    }
}
