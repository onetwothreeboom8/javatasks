package lab3;

public class Task1 {
    static class Car {

        String name;
        String model;
        int maxSpeed;
        double engineVolume;

        // Default constructor
        public Car() {
            this.name = "Unknown";
            this.model = "Unknown";
            this.maxSpeed = 0;
            this.engineVolume = 0.0;
        }

        // Constructor with parameters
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

        public void ride() {
            if (engineVolume > 2.2) {
                System.out.println(name + " " + model + ": Car is riding");
            } else {
                System.out.println(name + " " + model + ": Couldn't start engine");
            }
        }
    }

    public static void main(String[] args) {

        Car[] cars = new Car[5];

        cars[0] = new Car("Mercedes", "E230", 240, 2.4);
        cars[1] = new Car("Toyota", "Camry", 210, 2.0);
        cars[2] = new Car("BMW", "X5", 250, 3.0);
        cars[3] = new Car("Hyundai", "Elantra", 200, 1.8);
        cars[4] = new Car("Audi", "A6", 245, 2.8);

        // Вывод информации о машинах
        for (Car car : cars) {
            System.out.println(car);
        }

        System.out.println("-----");

        // Вызов метода ride()
        for (Car car : cars) {
            car.ride();
        }
    }
}
