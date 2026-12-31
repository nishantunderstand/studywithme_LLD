package GOF.A_Creational_DP.GOF_5_PrototypeDesignPattern.Level3_Registry;

import java.util.HashMap;
import java.util.Map;

public class StudentRegistry {
    // 0. Static Declaration
    private static final Map<String,Student> studentRegistry = new HashMap<>();

    // 1. Private Constructor || Do i need it ??
    private StudentRegistry() {  //  👈👈👈👈👈
    }

    // 2. Adder
    public static void addStudent(String name, Student student){
        studentRegistry.put(name,student.clone()); //<--  👈👈👈👈👈
    }

    // 3. Getter || Do I need this null Check ??
    public static Student getStudent(String name){
        Student template = studentRegistry.get(name);
        if(template==null){
            throw new IllegalArgumentException("Template Doesn't Exisits");
        }
        return template.clone(); //<--  👈👈👈👈👈
    }
}

// Do i need to update at both place or 1 Place ??