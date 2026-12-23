package in.sp.stringstack.oops.comparable_and_comparator;

import java.util.Comparator;

public class SortId implements Comparator<StudentClass> {
    @Override
    public int compare(StudentClass o1, StudentClass o2) {
      int value1 = o1.getId();
      int value2 = o2.getId();
      if(value1 > value2){
          return 1;
      } else if (value2 > value1) {
          return -1;
      }else {
          return 0;
      }
    }
}
