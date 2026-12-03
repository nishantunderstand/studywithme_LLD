package GOF.A_Creational_DP.GOF_4_BuilderDesignPattern._3_ClassBasedApproach;

public class Student {
    // 1. Immutable Field
    private final long id;
    private final String fname;
    private final String lname;
    private final int marks;

    // Static Getter Method for Builder
    // 2. Static Method Factory
    public static StudentBuilder getBuilder(){
        return new StudentBuilder();
    }

    // Constructor : All Args
    // 3. Private All Args Constuructor
    private Student(StudentBuilder builder) {
        this.id = builder.id;
        this.fname = builder.fname;
        this.lname = builder.lname;
        this.marks = builder.marks;
    }
    // 4. Getter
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

    // 5. ToStirng Optional
    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", fname='" + fname + '\'' +
                ", lname='" + lname + '\'' +
                ", marks=" + marks +
                '}';
    }



    public static class StudentBuilder{
        private long id;
        private String fname;
        private String lname;
        private int marks;

        //===========================

        public StudentBuilder setId(long id) {
            this.id = id;
            return this;
        }

        public StudentBuilder setFname(String fname) {
            this.fname = fname;
            return this;
        }

        public StudentBuilder setLname(String lname) {
            this.lname = lname;
            return this;
        }

        public StudentBuilder setMarks(int marks) {
            this.marks = marks;
            return this;
        }
        // ============== Student Class Hi Return it
        public Student build(){
            return new Student(this);
        }
    }
}
