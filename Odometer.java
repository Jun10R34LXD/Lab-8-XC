
/**
 * The Odometer class simulates a car's odometer and works with a FuelGauge.
 * @author Luis Castillo
 * @since 12/12/26
 * @Version V1.0
 */
public class Odometer
{
    /** The highest mileage shown before the odometer rolls over to 0. */
    public static final int MAX_MILEAGE = 999999;

    /** The car's fuel economy. */
    public static final int MILES_PER_GALLON = 24;

    private FuelGauge gauge;
    private int mileage;
    private int milesSinceAddingFuel;

    /**
     * Constructor that stores a safe copy of the gauge and the mileage.
     *
     * @param inGauge   The car's fuel gauge.
     * @param inMileage The car's starting mileage.
     */
    public Odometer(FuelGauge inGauge, int inMileage)
    {
        gauge = new FuelGauge(inGauge);
        mileage = inMileage;
        milesSinceAddingFuel = 0;
    }

    /**
     * Drives one mile, rolling over the mileage and burning fuel as needed.
     */
    public void drive()
    {
        if (mileage == MAX_MILEAGE)
        {
            mileage = 0;
        }
        else
        {
            mileage++;
        }

        milesSinceAddingFuel++;

        if (milesSinceAddingFuel % MILES_PER_GALLON == 0)
        {
            gauge.burnFuel();
        }
    }

    /**
     * Gets the amount of fuel left in the car.
     *
     * @return The gallons of fuel left.
     */
    public int getFuelGallons()
    {
        return gauge.getGallons();
    }

    /**
     * Builds a line showing the mileage and fuel left.
     *
     * @return The formatted mileage and gallons left.
     */
    public String toString()
    {
        return String.format("Mileage: %6d, Fuel(Gal Left): %2d",
                             mileage, gauge.getGallons());
    }
}
