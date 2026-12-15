
/**
 * The Odometer class simulates a car's odometer and works with a FuelGauge.
 * @author Luis Castillo
 * @since 12/12/26
 * @Version V1.0
 */
public class Odometer
{
    public static final int MAX_MILEAGE = 999999;

    public static final int MILES_PER_GALLON = 24;

    private FuelGauge gauge;
    private int mileage;
    private int milesSinceAddingFuel;

    public Odometer(FuelGauge inGauge, int inMileage)
    {
        gauge = new FuelGauge(inGauge);
        mileage = inMileage;
        milesSinceAddingFuel = 0;
    }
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
    public int getFuelGallons()
    {
        return gauge.getGallons();
    }
    public String toString()
    {
        return String.format("Mileage: %6d, Fuel(Gal Left): %2d",
                             mileage, gauge.getGallons());
    }
}