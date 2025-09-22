package lock;

public abstract class Lock {
    protected int batteryUsage;

    public abstract void setUsage();

    public int getBatteryUsage() {
        return batteryUsage;
    }
}
