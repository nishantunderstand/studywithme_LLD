package GOF.A_Creational_DP.GOF_2_FactoryMethod.Car_Level3_SimpleFactory;

// This Implementation is Simple Factory Method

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


class VechileFactory{
    public static Vechile getVechile(String vechile){
        switch(vechile){
            case "car" : return new Car();
            case "truck" : return new Truck();
            default :
                throw new IllegalArgumentException("Unknow Vechile Type");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Vechile car = VechileFactory.getVechile("car");
        car.start();
        car.stop();
    }
}
