package com.practice;





import java.util.ArrayList;
import java.util.Iterator;

public class EmployeeList {
    public static void main(String[] args) {
        // Create an ArrayList to store employee names
        ArrayList<String> employees = new ArrayList<>();

        // Adding employee names
        employees.add("Amit");
        employees.add("Sneha");
        employees.add("Rajesh");
        employees.add("Priya");

        // Display employee names using Iterator
        System.out.println("Employee Names:");
        Iterator<String> itr = employees.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }
    }
}
