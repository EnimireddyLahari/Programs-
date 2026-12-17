package com.Encapsulation;


class Student {
    private int marks;

    public void setMarks(int marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        } else {
            System.out.println("Invalid marks");
        }
    }

    public int getMarks() {
        return marks;
    }
}

public class StudentMarks {
    public static void main(String[] args) {
        Student obj = new Student();

        obj.setMarks(90);
        System.out.println("Marks: " + obj.getMarks());

        obj.setMarks(150);
        //System.out.println("Marks: " + obj.getMarks());
        
      }
}

