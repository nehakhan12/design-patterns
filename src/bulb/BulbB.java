package bulb;

public class BulbB extends Bulb {

    @Override
    public void setUsage() {
        // Simulate reading power usage from a data source
        powerUsage = 75;   // e.g., 75 watts for Brand B
    }
    public void setUsage(int usage) {
        powerUsage = usage;
    }
}