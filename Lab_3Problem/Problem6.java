package Lab_3Problem;

abstract class SmartDevice {
    boolean isOn = false;

    abstract void turnOn();
    abstract void turnOff();
    abstract void showPowerUsage();
}

class Light extends SmartDevice {
    void turnOn() {
        isOn = true;
        System.out.println("Light is ON.");
    }

    void turnOff() {
        isOn = false;
        System.out.println("Light is OFF.");
    }

    void showPowerUsage() {
        if (isOn)
            System.out.println("Power Usage: 50W");
        else
            System.out.println("Power Usage: 0W");
    }
}

class Fan extends SmartDevice {
    void turnOn() {
        isOn = true;
        System.out.println("Fan is ON.");
    }

    void turnOff() {
        isOn = false;
        System.out.println("Fan is OFF.");
    }

    void showPowerUsage() {
        if (isOn)
            System.out.println("Power Usage: 75W");
        else
            System.out.println("Power Usage: 0W");
    }
}

class AirConditioner extends SmartDevice {
    void turnOn() {
        isOn = true;
        System.out.println("Air Conditioner is ON.");
    }

    void turnOff() {
        isOn = false;
        System.out.println("Air Conditioner is OFF.");
    }

    void showPowerUsage() {
        if (isOn)
            System.out.println("Power Usage: 1500W");
        else
            System.out.println("Power Usage: 0W");
    }
}

public class Problem6 {
    public static void main(String[] args) {
        SmartDevice d;

        d = new Light();
        d.turnOn();
        d.showPowerUsage();

        System.out.println();

        d = new Fan();
        d.turnOn();
        d.showPowerUsage();

        System.out.println();

        d = new AirConditioner();
        d.turnOn();
        d.showPowerUsage();
    }
}
