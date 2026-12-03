package GOF.A_Creational_DP.GOF_5_PrototypeDesignPattern.Level2;

public class IntelligientStudent extends Student {

    private String specialization;

    // All-Args Constructor
    public IntelligientStudent(int id, String fname, String lname, int marks,String specialization) {
        super(id, fname, lname, marks);
        this.specialization = specialization;
    }

    // Copy - Constructor
    public IntelligientStudent(IntelligientStudent other) {
        super(other);
        this.specialization = other.specialization;
    }

    // Override clone
    @Override
    public IntelligientStudent clone(){
        return new IntelligientStudent(this);
    }


    @Override
    public String toString() {
        return "IntelligientStudent{" +
                "specialization='" + specialization + '\'' +
                '}';
    }
}
