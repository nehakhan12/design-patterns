package bulb;

public class BulbA extends Bulb {

    @Override
    public void setUsage() {
        // Simulate reading power usage from a data source
        powerUsage = 60;   // e.g., 60 watts for Brand A
    }
    public void setUsage(int usage) {
        powerUsage = usage;
    }
}