# Design Patterns
The following repository demonstrates the use of **abstract factory** and **factory method** design patterns to create smart home devices for multiple brands. These devices include a smart bulb and a smart lock. 

### Repository Structure
The src folder contains the packages factory, bulb, and lock. Also within the src folder is Client.java, which serves as the main test driver that creates a bulb from the Brand A factory, and a lock from the Brand B factory. In the root of the project is device_usage.txt, which contains sample usage data for the power and battery. Within the images folder is the png files for the UML diagram and output of the test driver. 

### UML Class Diagram
![UML diagram](images/diagram.png)
The following UML diagram represents the design of the system using a factory interface, SmartDevFactory, along with factory methods to create both the bulb and lock.


**Key Relationships**
- Client holds references to SmartDevFactory, Bulb, and Lock
- SmartDevFactory defines methods createBulb() and createLock()
- BrandAFactory and BrandBFactory implement the factory to produce brand-specific products
- Bulb and Lock are abstract products with usage properties (powerUsage or batteryUsage)
- BulbA/BulbB and LockA/LockB are the concrete product implementations


### Test Driver

The 'Client' class acts as the **manual test harness** for the Abstract Factory implementation.  
It verifies that each brand-specific factory can create the correct products and that usage values are set from an external data file.

#### Main Test Steps
The 'main' method performs the following actions:

1. **Create a Brand A Bulb**
    - Instantiates BrandAFactory
    - Calls createBulb() to obtain a bulb object
    - Reads power usage from device_usage.txt and calls setUsage() on the bulb
    - Prints the bulb’s power consumption to confirm the correct value was loaded

2. **Create a Brand B Lock**
    - Instantiates BrandBFactory
    - Calls createLock() to obtain a lock object
    - Reads battery usage from device_usage.txt and calls setUsage()
    - Prints the lock’s battery consumption to confirm the correct value was printed

3. **Factory Method Verification**
    - By calling setUsage() on each product after creation, the client demonstrates the **Factory Method** pattern for setting usage values separately from object construction

#### Expected Output
A successful run prints the power usage of the Brand A bulb and the battery usage of the Brand B lock, matching the values in device_usage.txt  

### Sample Output
For the values: 60
75
20
30 in device_usage.txt:

![Output test](images/test_output.png)


