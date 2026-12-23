package in.sp.stringstack.oops.comparable_and_comparator;

import java.util.Comparator;

public class SortHeight implements Comparator<StudentClass> {
    @Override
    public int compare(StudentClass o1, StudentClass o2) {
        float height1 = o1.getHeight();
        float height2 = o2.getHeight();
        if (height1 > height2){
            return 1;
        } else if (height2 > height1) {
            return -1;
        }else {
            return 0;
        }
    }
}
