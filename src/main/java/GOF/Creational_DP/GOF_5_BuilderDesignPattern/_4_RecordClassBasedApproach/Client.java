package GOF.Creational_DP.GOF_5_BuilderDesignPattern._4_RecordClassBasedApproach;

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
