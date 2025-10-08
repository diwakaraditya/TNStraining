package com.tns.assignments;

import java.util.Scanner;

class Student {
    Student() {
        System.out.println("here i create student object ");
    }
}

class Commission {
    String name, address, phone;
    double salesAmount;

    void acceptDetails() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name: ");
        name = sc.nextLine();
        System.out.print("Enter Address: ");
        address = sc.nextLine();
        System.out.print("Enter Phone: ");
        phone = sc.nextLine();
        System.out.print("Enter Sales Amount: ");
        salesAmount = sc.nextDouble();
    }

    void calculateCommission() {
        double commission = 0;
        if (salesAmount >= 100000)
            commission = salesAmount * 0.10;
        else if (salesAmount >= 50000)
            commission = salesAmount * 0.05;
        else if (salesAmount >= 30000)
            commission = salesAmount * 0.03;
        else
            commission = 0;

        System.out.println("Commission for " + name + " = Rs. " + commission);
    }
}

public class Assignment02 {
    public static void main(String[] args) {
        Student s = new Student();
        Commission c = new Commission();
        c.acceptDetails();
        c.calculateCommission();
    }
}
