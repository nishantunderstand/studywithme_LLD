package GOF.A_Creational_DP.GOF_2_FactoryMethod.Car_Level1;

interface Vechile{
    void start();
    void stop();
}


class Car implements Vechile{
    @Override
    public void start() {
        System.out.println("Car is Running....");
    }

    @Override
    public void stop() {
        System.out.println("Car is stopping....");
    }
}


class Truck implements Vechile{
    @Override
    public void start() {
        System.out.println("Truck is Running...");
    }

    @Override
    public void stop() {
        System.out.println("Truck is Stopping...");
    }
}

public class Main {
    public static void main(String[] args) {
        Vechile car = new Car();
        car.start();
        car.stop();
    }
}
