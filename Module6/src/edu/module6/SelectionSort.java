package edu.module6;

import java.util.Comparator;
import java.util.List;

/**
 * A simple selection sort utility that sorts a List<T> in-place
 * using the provided Comparator<T>. This intentionally avoids
 * using Collections.sort or List.sort per assignment instructions.
 */
public class SelectionSort {

    public static <T> void sort(List<T> list, Comparator<T> comparator) {
        if (list == null || comparator == null) {
            throw new IllegalArgumentException("List and comparator must not be null.");
        }
        final int n = list.size();
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (comparator.compare(list.get(j), list.get(minIndex)) < 0) {
                    minIndex = j;
                }
            }
            // swap i and minIndex if needed
            if (minIndex != i) {
                T tmp = list.get(i);
                list.set(i, list.get(minIndex));
                list.set(minIndex, tmp);
            }
        }
    }
}
