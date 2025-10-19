package edu.module6;

import java.util.Comparator;

public class RollnoComparator implements Comparator<Student> {
    @Override
    public int compare(Student a, Student b) {
        if (a == null && b == null) return 0;
        if (a == null) return -1;
        if (b == null) return 1;
        return Integer.compare(a.getRollno(), b.getRollno());
    }
}
