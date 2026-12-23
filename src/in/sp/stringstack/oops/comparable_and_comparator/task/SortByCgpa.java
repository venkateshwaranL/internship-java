package in.sp.stringstack.oops.comparable_and_comparator.task;

import java.util.Comparator;

public class SortByCgpa implements Comparator<StudentDetailsApplication> {
    @Override
    public int compare(StudentDetailsApplication o1, StudentDetailsApplication o2) {
        float value1 = o1.getCgpa();
        float value2 = o2.getCgpa();
        if (value1 > value2) {
            return 1;
        } else if (value2 > value1) {
            return -1;
        } else {
            return 0;
        }
    }
}
