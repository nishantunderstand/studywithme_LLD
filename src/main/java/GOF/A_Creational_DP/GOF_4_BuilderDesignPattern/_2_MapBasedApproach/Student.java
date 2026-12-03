package GOF.A_Creational_DP.GOF_4_BuilderDesignPattern._2_MapBasedApproach;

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


    public Student(Map<String,Object> map){
        if(map.containsKey("id")) this.id = (long) map.get("id");
        if(map.containsKey("fname")) this.fname = (String) map.get("fname");
        if(map.containsKey("lname")) this.lname = (String) map.get("lname");
        if(map.containsKey("marks")) this.marks = (int) map.get("marks");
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
