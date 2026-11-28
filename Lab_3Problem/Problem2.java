package Lab_3Problem;

abstract class Restaurant {
    abstract void placeOrder();
    abstract void prepareFood();
    abstract void estimateDeliveryTime();
}

class FastFoodRestaurant extends Restaurant {
    void placeOrder() {
        System.out.println("Fast food order placed.");
    }

    void prepareFood() {
        System.out.println("Preparing food using pre-cooked items.");
    }

    void estimateDeliveryTime() {
        System.out.println("Delivery Time: 20 minutes");
    }
}

class TraditionalRestaurant extends Restaurant {
    void placeOrder() {
        System.out.println("Traditional food order placed.");
    }

    void prepareFood() {
        System.out.println("Preparing freshly cooked food.");
    }

    void estimateDeliveryTime() {
        System.out.println("Delivery Time: 45 minutes");
    }
}

class DessertShop extends Restaurant {
    void placeOrder() {
        System.out.println("Dessert order placed.");
    }

    void prepareFood() {
        System.out.println("Preparing and decorating desserts.");
    }

    void estimateDeliveryTime() {
        System.out.println("Delivery Time: 30 minutes");
    }
}

public class Problem2 {
    public static void main(String[] args) {
        Restaurant r;

        r = new FastFoodRestaurant();
        r.placeOrder();
        r.prepareFood();
        r.estimateDeliveryTime();

        System.out.println();

        r = new TraditionalRestaurant();
        r.placeOrder();
        r.prepareFood();
        r.estimateDeliveryTime();

        System.out.println();

        r = new DessertShop();
        r.placeOrder();
        r.prepareFood();
        r.estimateDeliveryTime();
    }
}
