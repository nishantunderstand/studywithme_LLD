package GOF.A_Creational_DP.GOF_5_PrototypeDesignPattern.Level3_Registry;

public class Client {
    public static void main(String[] args) {
        Student og = new Student(1,"Aman","Kuamr",100);
        StudentRegistry.addStudent("Aman",og);


        Student s1 = StudentRegistry.getStudent("Aman");
        System.out.println(s1.toString());
        System.out.println("S1 : "+ s1.hashCode());

        System.out.println("====== Sunday, November 29, 2026 5:13:08 PM ======");

        Student s2 = StudentRegistry.getStudent("Aman");
        System.out.println(s2.toString());
        System.out.println("S2 : "+ s2.hashCode());





    }
}
