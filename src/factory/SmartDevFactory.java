package factory;

import bulb.Bulb;
import lock.Lock;

public interface SmartDevFactory {
    Bulb createBulb();
    Lock createLock();
}
