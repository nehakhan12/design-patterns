package bulb;

public abstract class Bulb {
    protected int powerUsage;

    public abstract void setUsage();

    public int getPowerUsage() {
        return powerUsage;
    }
}
