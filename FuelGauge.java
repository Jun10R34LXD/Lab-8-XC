
/**
 * The FuelGauge class simulates a car's fuel gauge.
 * @author Luis Castillo
 * @since 12/12/26
 * @Version v1.0
 */
public class FuelGauge
{
    public static final int MAX_FUEL = 15;

    private int gallons;

    public FuelGauge(int startGallons)
    {
        gallons = startGallons;
    }
    public FuelGauge(FuelGauge object2)
    {
        gallons = object2.gallons;
    }
    public int getGallons()
    {
        return gallons;
    }
    public void addFuel()
    {
        if (gallons < MAX_FUEL)
        {
            gallons++;
        }
    }
    public void fillUp()
    {
        while (gallons < MAX_FUEL)
        {
            addFuel();
        }
    }
    public void burnFuel()
    {
        if (gallons > 0)
        {
            gallons--;
        }
    }
}