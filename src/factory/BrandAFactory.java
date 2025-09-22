package factory;
import bulb.Bulb;
import bulb.BulbA;
import lock.Lock;
import lock.LockA;

public class BrandAFactory implements SmartDevFactory {

    @Override
    public Bulb createBulb() {
        Bulb bulb = new BulbA();
        bulb.setUsage();  // Factory Method
        return bulb;
    }

    @Override
    public Lock createLock() {
        Lock lock = new LockA();
        lock.setUsage();  // Factory Method
        return lock;
    }
}
