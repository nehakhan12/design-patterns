import factory.*;
import bulb.*;
import lock.*;
import java.io.*;
import java.util.Scanner;

public class Client {
    private SmartDevFactory factory;
    private Bulb bulb;
    private Lock lock;
    private int[] usageValues;

    public Client() {
        loadUsageFromFile();
    }

    private void loadUsageFromFile() {
        try {
            Scanner scanner = new Scanner(new File("../device_usage.txt"));
            usageValues = new int[4];
            for (int i = 0; i < 4; i++) {
                usageValues[i] = scanner.nextInt();
            }
            scanner.close();
        } catch (Exception e) {
            // Default values if file reading fails
            usageValues = new int[]{60, 75, 20, 30};
        }
    }

    public void configureDevice(SmartDevFactory factory) {
        this.factory = factory;
    }

    public void createBulb() {
        this.bulb = factory.createBulb();

        if (bulb instanceof BulbA) {
            ((BulbA) bulb).setUsage(usageValues[0]);
        } else if (bulb instanceof BulbB) {
            ((BulbB) bulb).setUsage(usageValues[1]);
        }
    }

    public void createLock() {
        this.lock = factory.createLock();

        if (lock instanceof LockA) {
            ((LockA) lock).setUsage(usageValues[2]);
        } else if (lock instanceof LockB) {
            ((LockB) lock).setUsage(usageValues[3]);
        }
    }

    public void displayBulbInfo() {
        if (bulb != null) {
            System.out.println("Bulb created with power usage: " + bulb.getPowerUsage() + "W");
        }
    }

    public void displayLockInfo() {
        if (lock != null) {
            System.out.println("Lock created with battery usage: " + lock.getBatteryUsage() + " mAh");
        }
    }

    public static void main(String[] args) {
        Client client = new Client();

        System.out.println("Testing Brand A Factory");
        client.configureDevice(new BrandAFactory());
        client.createBulb();
        client.displayBulbInfo();

        System.out.println("\nTesting Brand B Factory");
        client.configureDevice(new BrandBFactory());
        client.createLock();
        client.displayLockInfo();

        System.out.println("\nAdditional Testing");
        SmartDevFactory brandAFactory = new BrandAFactory();
        SmartDevFactory brandBFactory = new BrandBFactory();

        // Create Brand A Bulb
        Client clientA = new Client();
        clientA.configureDevice(brandAFactory);
        clientA.createBulb();

        // Create Brand B Lock
        Client clientB = new Client();
        clientB.configureDevice(brandBFactory);
        clientB.createLock();

        System.out.println("Brand A Bulb Power Usage: " + clientA.bulb.getPowerUsage() + "W");
        System.out.println("Brand B Lock Battery Usage: " + clientB.lock.getBatteryUsage() + " mAh");
    }
}