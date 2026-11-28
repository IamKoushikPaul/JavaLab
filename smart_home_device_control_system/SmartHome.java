package smart_home_device_control_system;
    
abstract class SmartDevice{
    protected boolean isOn = false;
    abstract void turnOn();
    abstract void turnOff();
    abstract void showStatus();
}

class Light extends SmartDevice{
private int brightness = 0;

public void turnOn(){
    isOn = true;
    brightness = 70;
    System.out.println("Light is turned on with brightness: "+brightness +"%brightness");

}
public void turnOff(){
    isOn = false;
    brightness = 0;
    System.out.println("Light is turned off");

}
public void showStatus(){
    if(isOn){
        System.out.println("Light is on with brightness: "+brightness +"%brightness");
    }else{
        System.out.println("Light is off");
         }
    }

}

class Fan extends SmartDevice{
    private int speed = 0;
    public void turnOn(){
        isOn = true;
        speed = 3;
        System.out.println("Fan is turned on with speed: "+speed);
    }
    public void turnOff(){
        isOn = false;
        speed = 0;
        System.out.println("Fan is turned off");
    }
    public void showStatus(){
        if(isOn){
            System.out.println("Fan is on with speed: "+speed);
        }else{
            System.out.println("Fan is off");
        }
    }

}
class AirConditioner extends SmartDevice{
    private int temperature = 0;
    public void turnOn(){
        isOn = true;
        temperature = 24;
        System.out.println("Air Conditioner is turned on with temperature: "+temperature +"°C");
    }
    public void turnOff(){
        isOn = false;
        temperature = 0;
        System.out.println("Air Conditioner is turned off");
    }
    public void showStatus(){
        if(isOn){
            System.out.println("Air Conditioner is on with temperature: "+temperature +"°C");
        }else{
            System.out.println("Air Conditioner is off");
        }
    }

}
public class SmartHome {
    public static void main(String[] args){
        
        Light light = new Light();
        Fan fan = new Fan();
        AirConditioner ac = new AirConditioner();

        light.turnOn();
        light.showStatus();
        light.turnOff();
        light.showStatus();

        fan.turnOn();
        fan.showStatus();
        fan.turnOff();
        fan.showStatus();

        ac.turnOn();
        ac.showStatus();
        ac.turnOff();
        ac.showStatus();
    }
    
}
