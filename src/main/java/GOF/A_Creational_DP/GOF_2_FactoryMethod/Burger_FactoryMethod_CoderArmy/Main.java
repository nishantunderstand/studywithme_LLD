package GOF.A_Creational_DP.GOF_2_FactoryMethod.Burger_FactoryMethod_CoderArmy;

interface Burger{
    void prepare();
}
class VegBurger implements Burger{
    @Override
    public void prepare() {
        System.out.println("Veg Burger......");
    }
}
class ChickenBurger implements Burger{
    @Override
    public void prepare() {
        System.out.println("Chicken Burger.....");
    }
}

abstract class BurgerFactory{
    abstract Burger createBurger(String type);
}


public class Main {
}
