package Lab_3Problem;

abstract class Delivery {
    int distance = 15;

    abstract int calculateCharge();
}

class BikeDelivery extends Delivery {
    int calculateCharge() {
        return distance * 8;
    }
}

class CarDelivery extends Delivery {
    int calculateCharge() {
        return distance * 15;
    }
}

class DroneDelivery extends Delivery {
    int calculateCharge() {
        return distance * 25;
    }
}

public class Problem8 {
    public static void main(String[] args) {
        Delivery d;

        d = new BikeDelivery();
        System.out.println("Bike Delivery");
        System.out.println("Distance: " + d.distance + " km");
        System.out.println("Charge: " + d.calculateCharge());
        System.out.println();

        d = new CarDelivery();
        System.out.println("Car Delivery");
        System.out.println("Distance: " + d.distance + " km");
        System.out.println("Charge: " + d.calculateCharge());
        System.out.println();

        d = new DroneDelivery();
        System.out.println("Drone Delivery");
        System.out.println("Distance: " + d.distance + " km");
        System.out.println("Charge: " + d.calculateCharge());
    }
}
