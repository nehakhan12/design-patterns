
package lock;

public class LockA extends Lock {

    @Override
    public void setUsage() {
        // Simulate reading battery consumption from a data source
        batteryUsage = 20;   // e.g., 20 mAh per day for Brand A
    }
    public void setUsage(int usage) {
        batteryUsage = usage;
    }
}
