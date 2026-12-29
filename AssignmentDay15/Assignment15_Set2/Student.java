
public class Student {

    private int studentId;
    private String name;
    private double fee;
    private int siblings;
    private double scholarshipPercentage;
    private boolean earlyBird;

    public Student(int studentId, String name, double fee,
                   int siblings, double scholarshipPercentage,
                   boolean earlyBird) {
        this.studentId = studentId;
        this.name = name;
        this.fee = fee;
        this.siblings = siblings;
        this.scholarshipPercentage = scholarshipPercentage;
        this.earlyBird = earlyBird;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public double getFee() {
        return fee;
    }

    public int getSiblings() {
        return siblings;
    }

    public double getScholarshipPercentage() {
        return scholarshipPercentage;
    }

    public boolean isEarlyBird() {
        return earlyBird;
    }
}
