package GOF.A_Creational_DP.GOF_5_PrototypeDesignPattern.Level2;

public class Client {
    public static void main(String[] args) {
        Student s1 = new Student(1,"Aman","Kuamr",100);
        System.out.println("====== Student  ======");
        System.out.println("s1: " +s1.hashCode());
        Student s2 = s1.clone();
        System.out.println("s2: "+s2.hashCode());

        System.out.println("====== Intelligient Student  ======");
        IntelligientStudent is1 = new IntelligientStudent(1,"Aman","Kuamr",100,"Science");
        IntelligientStudent is2 = is1.clone();

        System.out.println("is1: " +is1.hashCode());
        System.out.println("is2: "+is1.hashCode());
    }
}
