//Student Name: Felix Offei
//Student ID: 22441193
//Question Num2: Inheritance

public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {
                new Trotro("GR-1234-24", 15, 5.00, "Legon to Madina"),

                new Taxi("GR-5678-24", 10.00, true),

                new IntercityBus("AS-1234-25", 45, 30.00, "STC"),

                new VipBus("GT-9876-25", 30, 50.00, "VIP Jeoun", true)
        };

        for (Vehicle vehicle : vehicles) {

            System.out.println(vehicle.getDetails());

            System.out.printf("Fare for 20 km: GHS %.2f%n",
                    vehicle.calculateFare(20));

            System.out.println();
        }
    }
}



