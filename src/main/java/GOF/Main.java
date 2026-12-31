package GOF;

class Student{
    private final int id;
    private final String fname;
    private final String lname;

    public static StudentBuilder getBuilder(){
        return new StudentBuilder();
    }

    public Student(StudentBuilder other) {
        this.id = other.id;
        this.fname = other.fname;
        this.lname = other.lname;
    }
    public int getId() {
        return id;
    }

    public String getFname() {
        return fname;
    }

    public String getLname() {
        return lname;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", fname='" + fname + '\'' +
                ", lname='" + lname + '\'' +
                '}';
    }

    public static class StudentBuilder{
        private int id;
        private String fname;
        private String lname;

        public StudentBuilder setId(int id) {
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

        public Student build(){
            return new Student(this);
        }
    }
}


public class Main {
    public static void main(String[] args) {
        Student s1 = Student.getBuilder()
                .setId(1)
                .setFname("Aman")
                .setLname("Kumar")
                .build();

        System.out.println(s1);
    }
}
