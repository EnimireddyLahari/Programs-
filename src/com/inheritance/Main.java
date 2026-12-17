package com.inheritance;


class Person {
    String name;

    Person(String name) {
        this.name = name;
    }
}

class Employe extends Person {
    int employeeId;
    double salary;

    Employe(String name, int employeeId, double salary) {
        super(name);
        this.employeeId = employeeId;
        this.salary = salary;
    }
}

class Develope extends Employe {
    String programmingLanguage;
    int experience;

    Develope(String name, int employeeId, double salary,
              String programmingLanguage, int experience) {
        super(name, employeeId, salary);
        this.programmingLanguage = programmingLanguage;
        this.experience = experience;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Salary: " + salary);
        System.out.println("Language: " + programmingLanguage);
        System.out.println("Experience: " + experience + " years");
    }
}

public class Main {
    public static void main(String[] args) {
        Develope obj = new Develope("Ram", 101, 40000, "Java", 2 );
       
        obj.display();
    }
}

