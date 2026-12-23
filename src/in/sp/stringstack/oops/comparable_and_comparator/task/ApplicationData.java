package in.sp.stringstack.oops.comparable_and_comparator.task;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class ApplicationData {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        boolean res;
        ArrayList<StudentDetailsApplication> al = new ArrayList<StudentDetailsApplication>();
        do {
            System.out.println("Enter the Student Details:");
            StudentDetailsApplication sdp = new StudentDetailsApplication();
            System.out.println("Enter the id:");
            sdp.setId(obj.nextInt());
            obj.nextLine();
            System.out.println("Enter the Name:");
            sdp.setName(obj.nextLine());
            System.out.println("Enter the Reg:");
            sdp.setRegNo(obj.nextLong());
            System.out.println("Enter the CGPA:");
            sdp.setCgpa(obj.nextFloat());
            System.out.println("You want to add Another Student Data ?");
            String value = obj.next();
            obj.nextLine();
            al.add(sdp);
            res = (value.equalsIgnoreCase("Yes")) ? true : false;
        } while (res);
        System.out.println("Which Field you want to Sort:");
        String field = obj.nextLine();
        SortByRegNo sbr = new SortByRegNo();
        SortByCgpa sbcg = new SortByCgpa();
        if (field.equalsIgnoreCase("RegNo")) {
            Collections.sort(al, sbr);
            System.out.println(al);
        } else if (field.equalsIgnoreCase("Cgpa")) {
            Collections.sort(al, sbcg);
            System.out.println(al);
        } else {
            System.out.println("Enter the Correct Data:");
            System.out.println("Default value" + al);
        }
    }
}
