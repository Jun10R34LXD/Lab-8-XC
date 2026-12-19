
/**
 * Demonstrates the FuelGauge and Odometer classes with two cars.
 * @author Luis Castillo
 * @since 12/12/26
 * @Version V1.0
 */
public class OdometerDemo
{
    /**
     * Runs the two test cases.
     *
     * @param args Command line arguments (not used).
     */
    public static void main(String[] args)
    {
        runCar("Car1", 6, 1000);
        runCar("Car2", 8, 999850);
    }

    /**
     * Fills up a car and drives it until the tank is empty.
     *
     * @param carName   The label for the car.
     * @param startFuel The gallons in the tank before filling up.
     * @param startMiles The car's starting mileage.
     */
    private static void runCar(String carName, int startFuel, int startMiles)
    {
        FuelGauge gauge = new FuelGauge(startFuel);
        System.out.println(carName + " gas level: " + gauge.getGallons());
        System.out.println(carName + " is filling up");
        gauge.fillUp();
        System.out.println(carName + " gas level: " + gauge.getGallons());
        System.out.println(carName + " is off");
        System.out.println("------------------");

        Odometer car = new Odometer(gauge, startMiles);

        while (car.getFuelGallons() > 0)
        {
            car.drive();
            System.out.println(car);
        }

        System.out.println("Out of gas!");
    }
}
