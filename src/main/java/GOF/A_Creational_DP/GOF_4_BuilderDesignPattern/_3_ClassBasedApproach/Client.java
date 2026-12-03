package GOF.A_Creational_DP.GOF_4_BuilderDesignPattern._3_ClassBasedApproach;

public class Client {
    public static void main(String[] args) {
        Student s1 = Student.getBuilder()
                .setId(101L)
                .build();

        System.out.println(s1);
    }
}
