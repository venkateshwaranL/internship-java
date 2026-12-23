package in.sp.stringstack.oops.comparable_and_comparator.task;

import java.util.Comparator;

public class SortByRegNo implements Comparator<StudentDetailsApplication> {
    @Override
    public int compare(StudentDetailsApplication o1, StudentDetailsApplication o2) {
        long regNo1 = o1.getRegNo();
        long regNo2 = o2.getRegNo();
        if (regNo1 > regNo2) {
            return 1;
        } else if (regNo2 > regNo1) {
            return -1;
        } else {
            return 0;
        }
    }
}
