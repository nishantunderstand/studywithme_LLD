package GOF.A_Creational_DP.GOF_4_BuilderDesignPattern._2_MapBasedApproach;

import java.util.HashMap;
import java.util.Map;

public class Client {
    public static void main(String[] args) {

        Map<String,Object> studentConfig = new HashMap<>();
        studentConfig.put("id",1L);
        studentConfig.put("fname","Aman");
        studentConfig.put("lname","Kumar");
        studentConfig.put("marks",100);

        Student s1 = new Student(studentConfig);
        System.out.println(s1);
    }
}
