package in.sp.stringstack.oops.comparable_and_comparator;

public class StudentClass /*implements Comparable<StudentClass>*/ {

    private int id;
    private String name;
    private float height;

    public StudentClass() {

    }

    public StudentClass(int id, String name, float height) {
        this.id = id;
        this.name = name;
        this.height = height;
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

    public float getHeight() {
        return height;
    }

    public void setHeight(float height) {
        this.height = height;
    }

    @Override
    public String toString() {
        return id + " " + name + " " + height;
    }


//    @Override
//    public int compareTo(StudentClass o2) {
//        Integer value1 = this.name.length();
//        Integer value2 = o2.name.length();
//        if (value1 > value2) {
//            return 1;
//        } else if (value2 > value1) {
//            return -1;
//        } else {
//            return 0;
//        }
//    }
}
