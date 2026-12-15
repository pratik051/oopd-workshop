package task08;

public abstract class Appliance {
    public void turnOn() {
        System.out.println("Appliance is turned on.");
    }
    public abstract void operate();
}
