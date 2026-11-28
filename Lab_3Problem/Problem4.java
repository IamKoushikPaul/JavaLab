package Lab_3Problem;

abstract class RideService {
    int distance = 10;
    int baseFare = 50;

    abstract void requestRide();
    abstract int calculateFare();
    abstract void showRideDetails();
}

class BikeRide extends RideService {
    void requestRide() {
        System.out.println("Bike ride requested.");
    }

    int calculateFare() {
        return baseFare + (distance * 10);
    }

    void showRideDetails() {
        System.out.println("Distance: " + distance + " km");
        System.out.println("Bike Fare: " + calculateFare());
    }
}

class CarRide extends RideService {
    void requestRide() {
        System.out.println("Car ride requested.");
    }

    int calculateFare() {
        return baseFare + (distance * 20);
    }

    void showRideDetails() {
        System.out.println("Distance: " + distance + " km");
        System.out.println("Car Fare: " + calculateFare());
    }
}

class LuxuryRide extends RideService {
    void requestRide() {
        System.out.println("Luxury ride requested.");
    }

    int calculateFare() {
        return baseFare + (distance * 35);
    }

    void showRideDetails() {
        System.out.println("Distance: " + distance + " km");
        System.out.println("Luxury Fare: " + calculateFare());
    }
}

public class Problem4 {
    public static void main(String[] args) {
        RideService r;

        r = new BikeRide();
        r.requestRide();
        r.showRideDetails();

        System.out.println();

        r = new CarRide();
        r.requestRide();
        r.showRideDetails();

        System.out.println();

        r = new LuxuryRide();
        r.requestRide();
        r.showRideDetails();
    }
}
