package GOF.A_Creational_DP.GOF_5_PrototypeDesignPattern.Level3_Registry;

public class Student implements Prototype<Student> {
    private int id;
    private String fname;
    private String lname;
    private int marks;

    // All Constructor
    public Student(int id, String fname, String lname, int marks) {
        this.id = id;
        this.fname = fname;
        this.lname = lname;
        this.marks = marks;
    }

    // Copy Constructor
    public Student(Student other) {
        this.id = other.id;
        this.fname = other.fname;
        this.lname = other.lname;
        this.marks = other.marks;
    }

    // Clone Interface Implementation
    @Override
    public Student clone() {
        return new Student(this);
    }


    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", fname='" + fname + '\'' +
                ", lname='" + lname + '\'' +
                ", marks=" + marks +
                '}';
    }
}
