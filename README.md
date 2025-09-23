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

### Sample Output
![Output test](images/test_output.png)
