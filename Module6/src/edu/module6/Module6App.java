package edu.module6;

import java.util.ArrayList;
import java.util.List;

public class Module6App {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();

        // Add 10 sample students
        students.add(new Student(105, "Aaliyah Chen", "123 Maple St"));
        students.add(new Student(101, "Bruno Diaz", "45 Oak Ave"));
        students.add(new Student(110, "Carlos Gomez", "9 Pine Rd"));
        students.add(new Student(103, "Diana Prince", "88 Cedar Blvd"));
        students.add(new Student(108, "Evan Wright", "701 Birch Ln"));
        students.add(new Student(102, "Fatima Noor", "16 Aspen Ct"));
        students.add(new Student(109, "Gabe Kim", "54 Elm St"));
        students.add(new Student(104, "Hannah Lee", "390 Willow Way"));
        students.add(new Student(106, "Isha Patel", "72 Poplar Dr"));
        students.add(new Student(107, "Jamal Carter", "5 Spruce Ter"));

        System.out.println("Unsorted:");
        print(students);

        // Sort by name (A-Z)
        SelectionSort.sort(students, new NameComparator());
        System.out.println("\nSorted by name (A-Z):");
        print(students);

        // Sort by roll number (ascending)
        SelectionSort.sort(students, new RollnoComparator());
        System.out.println("\nSorted by roll number (ascending):");
        print(students);
    }

    private static void print(List<Student> students) {
        for (Student s : students) {
            System.out.println(s);
        }
    }
}
