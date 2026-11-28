package car;
public class Car {



    protected static final String brand = "Opel jaj";
    protected static String model;
    protected final int power;

    public Car(int power) {

        this.power = power;


    }

    public static void brake() {
        System.out.println("El veehicle esta frenant");
    }

        public void accelerate() {

        System.out.println("El vehicle esta accelerant");

    }


    }


