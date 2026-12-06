package LInked;

import java.util.LinkedList;

public class linkedlist {

    public static void main(String[] args) {
        LinkedList<String> students = new LinkedList<>();

        //add students
        students.add("Arwa");
        students.add("Maryam");
        students.add("yusif");
        students.add("Joseph");
        students.add("Neva");

        // Get specific value by index
        System.out.println(students.get(2));

        // Get the size of linkedlist
        System.out.println(students.size());

        // Foreach loop
        for (String name : students) {
            System.out.println(name);
        }
        // Remove Joseph (index 3
        students.remove(3);

        //Display after removing
        for (String name : students) {
            System.out.println(name);
        }
        // Replace Neva with Dalia
        students.set(3, "Dalia");

        // Display after replacing
        for (String name : students) {
            System.out.println(name);
        }

        // Clear all elements
        students.clear();

        // Display final size
        System.out.println(students.size());

    }

}
