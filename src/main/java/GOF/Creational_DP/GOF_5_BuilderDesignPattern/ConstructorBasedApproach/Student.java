package GOF.Creational_DP.GOF_5_BuilderDesignPattern.ConstructorBasedApproach;

import java.util.Map;

public class Student {
    private long id;
    private String fname;
    private String lname;
    private int marks;

    public Student(long id, String fname, String lname, int marks) {
        this.id = id;
        this.fname = fname;
        this.lname = lname;
        this.marks = marks;
    }

    public long getId() {
        return id;
    }

    public String getFname() {
        return fname;
    }

    public String getLname() {
        return lname;
    }

    public int getMarks() {
        return marks;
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
