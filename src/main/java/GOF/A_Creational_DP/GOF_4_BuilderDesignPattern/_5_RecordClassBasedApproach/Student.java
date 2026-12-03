package GOF.A_Creational_DP.GOF_4_BuilderDesignPattern._5_RecordClassBasedApproach;


// Change is Here ==================
public record Student(
        long id,
        String fname,
        String lname,
        int marks
) {

    // Static Getter Method for Builder
    // 2. Static Method Factory
    public static StudentBuilder getBuilder(){
        return new StudentBuilder();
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


        // Change is here =====================
        public Student build(){
            return new Student(id,fname,lname,marks); //<--
        }
    }
}
