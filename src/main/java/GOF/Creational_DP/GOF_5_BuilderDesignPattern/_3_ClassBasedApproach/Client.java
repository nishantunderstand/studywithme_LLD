package GOF.Creational_DP.GOF_5_BuilderDesignPattern._3_ClassBasedApproach;

public class Client {
    public static void main(String[] args) {
        Student s1 = Student.getBuilder()
                .setId(101L)
                .build();

        System.out.println(s1);
    }
}
