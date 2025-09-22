package lock;

public class LockB extends Lock {

    @Override
    public void setUsage() {
        // Simulate reading battery consumption from a data source
        batteryUsage = 20;   // e.g., 30 mAh per day for Brand B
    }
    public void setUsage(int usage) {
        batteryUsage = usage;
    }
}