package SOLID.SOLID_4c_LISKOV_Bad;

public class Dog extends Animal {

    void eat(){
        throw new RuntimeException("Dog cannot eat");
    }
}
