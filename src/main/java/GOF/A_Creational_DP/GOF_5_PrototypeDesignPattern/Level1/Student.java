package GOF.A_Creational_DP.GOF_5_PrototypeDesignPattern.Level1;

public class Student implements Prototype<Student> {
    private int id;
    private String fname;
    private String lname;
    private int marks;
    // 1. Public Constructor
    public Student(int id, String fname, String lname, int marks) {
        this.id = id;
        this.fname = fname;
        this.lname = lname;
        this.marks = marks;
    }

    // 2. Copy Constructor Private
    private Student(Student other) {
        this.id = other.id;
        this.fname = other.fname;
        this.lname = other.lname;
        this.marks = other.marks;
    }

    @Override
    public Student clone() {
        return new Student(this);
    }
}
