
abstract class SmartDevice {

    abstract void turnOn();

    abstract void turnOff();

    abstract void showStatus();
}

class Light extends SmartDevice {

    int brightness = 70;
    boolean isOn = false;

    void turnOn() {
        isOn = true;
        System.out.println("Light is ON");
    }

    void turnOff() {
        isOn = false;
        System.out.println("Light is OFF");
    }

    void showStatus() {
        if (isOn) {
            System.out.println("Light Brightness: " + brightness + "%");
        } else {
            System.out.println("Light is OFF");
        }
    }
}

class Fan extends SmartDevice {

    int speed = 3;
    boolean isOn = false;

    void turnOn() {
        isOn = true;
        System.out.println("Fan is ON");
    }

    void turnOff() {
        isOn = false;
        System.out.println("Fan is OFF");
    }

    void showStatus() {
        if (isOn) {
            System.out.println("Fan Speed: " + speed);
        } else {
            System.out.println("Fan is OFF");
        }
    }
}

class AirConditioner extends SmartDevice {

    int temperature = 24;
    boolean isOn = false;

    void turnOn() {
        isOn = true;
        System.out.println("Air Conditioner is ON");
    }

    void turnOff() {
        isOn = false;
        System.out.println("Air Conditioner is OFF");
    }

    void showStatus() {
        if (isOn) {
            System.out.println("AC Temperature: " + temperature + "°C");
        } else {
            System.out.println("Air Conditioner is OFF");
        }
    }
}

public class SmartHomeSystem {

    public static void main(String[] args) {

        SmartDevice light = new Light();
        SmartDevice fan = new Fan();
        SmartDevice ac = new AirConditioner();

        System.out.println("SMART HOME SYSTEM");

        light.turnOn();
        fan.turnOn();
        ac.turnOn();

        System.out.println("\nDEVICE STATUS");

        light.showStatus();
        fan.showStatus();
        ac.showStatus();

        System.out.println("\nTURNING OFF DEVICES");

        light.turnOff();
        fan.turnOff();
        ac.turnOff();
    }
}
