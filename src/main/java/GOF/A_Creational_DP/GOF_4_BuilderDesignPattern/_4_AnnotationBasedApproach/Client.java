package GOF.A_Creational_DP.GOF_4_BuilderDesignPattern._4_AnnotationBasedApproach;

public class Client {
    public static void main(String[] args) {
        Student s1 = Student.getBuilder()
                .setId(104L)
                .setFname("Suresh")
                .setLname("Kumar")
                .build();

        System.out.println(s1);
    }
}
