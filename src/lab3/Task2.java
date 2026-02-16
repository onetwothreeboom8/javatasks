package lab3;

public class Task2 {
    static class Car {

        String name;
        String model;
        int maxSpeed;
        double engineVolume;

        public Car(String name, String model, int maxSpeed, double engineVolume) {
            this.name = name;
            this.model = model;
            this.maxSpeed = maxSpeed;
            this.engineVolume = engineVolume;
        }

        @Override
        public String toString() {
            return "Car: " + name + " " + model + ", "
                    + maxSpeed + "km/h, "
                    + engineVolume + " liters";
        }
    }

    public static void main(String[] args) {

        Car[] cars = new Car[10];

        cars[0] = new Car("Mercedes", "E230", 240, 2.4);
        cars[1] = new Car("Toyota", "Camry", 210, 2.0);
        cars[2] = new Car("BMW", "X5", 250, 3.0);
        cars[3] = new Car("Hyundai", "Elantra", 200, 1.8);
        cars[4] = new Car("Audi", "A6", 245, 2.8);
        cars[5] = new Car("Porsche", "911", 320, 3.8);
        cars[6] = new Car("Lexus", "RX350", 215, 3.5);
        cars[7] = new Car("Ferrari", "F8", 340, 3.9);
        cars[8] = new Car("Kia", "Rio", 180, 1.6);
        cars[9] = new Car("Lamborghini", "Huracan", 325, 5.2);

        Car fastest = cars[0];

        for (int i = 1; i < cars.length; i++) {
            if (cars[i].maxSpeed > fastest.maxSpeed) {
                fastest = cars[i];
            }
        }

        System.out.println("Fastest car:");
        System.out.println(fastest.toString());
    }
}
