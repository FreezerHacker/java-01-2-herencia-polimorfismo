package car;

public class Main {
    public static void main(String[] args) {

        Car.brake();

        Car micochenuevo = new Car(150);
        micochenuevo.accelerate();
        Car.model = "Corsa";
        System.out.println(Car.model);

    }
}