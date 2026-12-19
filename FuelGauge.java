
/**
 * The FuelGauge class simulates a car's fuel gauge.
 * @author Luis Castillo
 * @since 12/12/26
 * @Version v1.0
 */
public class FuelGauge
{
    /** The most fuel the tank can hold, in gallons. */
    public static final int MAX_FUEL = 15;

    private int gallons;

    /**
     * Constructor that sets the starting amount of fuel.
     *
     * @param startGallons The gallons of fuel in the tank.
     */
    public FuelGauge(int startGallons)
    {
        gallons = startGallons;
    }

    /**
     * Copy constructor that makes a copy of another FuelGauge object.
     *
     * @param object2 The FuelGauge object to copy.
     */
    public FuelGauge(FuelGauge object2)
    {
        gallons = object2.gallons;
    }

    /**
     * Gets the current amount of fuel.
     *
     * @return The gallons of fuel in the tank.
     */
    public int getGallons()
    {
        return gallons;
    }

    /**
     * Adds one gallon of fuel if the tank is not full.
     */
    public void addFuel()
    {
        if (gallons < MAX_FUEL)
        {
            gallons++;
        }
    }

    /**
     * Fills the tank to MAX_FUEL.
     */
    public void fillUp()
    {
        while (gallons < MAX_FUEL)
        {
            addFuel();
        }
    }

    /**
     * Burns one gallon of fuel if the tank is not empty.
     */
    public void burnFuel()
    {
        if (gallons > 0)
        {
            gallons--;
        }
    }
}
