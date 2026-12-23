package in.sp.stringstack.oops.comparable_and_comparator.task;

public class StudentDetailsApplication {
    private int id;
    private String name;
    private long regNo;
    private float cgpa;

    public StudentDetailsApplication() {

    }

    public StudentDetailsApplication(int id, String name, long regNo, float cgpa) {
        this.id = id;
        this.name = name;
        this.regNo = regNo;
        this.cgpa = cgpa;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getRegNo() {
        return regNo;
    }

    public void setRegNo(long regNo) {
        this.regNo = regNo;
    }

    public float getCgpa() {
        return cgpa;
    }

    public void setCgpa(float cgpa) {
        this.cgpa = cgpa;
    }

    @Override
    public String toString() {
        return getId()+" "+getName()+" "+getRegNo()+" "+getCgpa();
    }
}
