
package factory;

import bulb.Bulb;
import bulb.BulbB;
import lock.Lock;
import lock.LockB;

public class BrandBFactory implements SmartDevFactory {

    @Override
    public Bulb createBulb() {
        Bulb bulb = new BulbB();
        bulb.setUsage();  // Factory Method
        return bulb;
    }

    @Override
    public Lock createLock() {
        Lock lock = new LockB();
        lock.setUsage();  // Factory Method
        return lock;
    }
}
