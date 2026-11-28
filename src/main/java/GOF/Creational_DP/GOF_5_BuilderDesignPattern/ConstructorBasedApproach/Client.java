package GOF.Creational_DP.GOF_5_BuilderDesignPattern.ConstructorBasedApproach;

import java.util.HashMap;
import java.util.Map;

public class Client {
    public static void main(String[] args) {
        Student s1 = new Student(101L,"Aman","Kumar",100);
        System.out.println(s1);
    }
}
