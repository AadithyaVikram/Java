package demoexamples.shoppingcart;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Student {
    // Attributes of the Student class
    private String name;
    private char grade;

    // Constructor to initialize the Student object
    public Student(String name, char grade) {
        this.name = name;
        this.grade = grade;
    }

    // Getter method for the name
    public String getName() {
        return name;
    }

    // Setter method for the name
    public void setName(String name) {
        this.name = name;
    }

    // Getter method for the grade
    public char getGrade() {
        return grade;
    }

    // Setter method for the grade
    public void setGrade(char grade) {
        this.grade = grade;
    }

    // Method to display the details of the student
    public void displayInfo() {
        System.out.println("Student Name: " + name);
        System.out.println("Student Grade: " + grade);
    }

    // Main method to create and manipulate Student objects
    public static void main(String[] args) {
        // Creating a Student object
        Student student = new Student("Alice", 'A');
        Student student2 = new Student("Bob", 'B');
        Student student3 = new Student("Charlie", 'C');
        Student student4=new Student("Harshitha", 'A');

        List<Student> s=new ArrayList<>();
        s.add(student);
        s.add(student2);
        s.add(student3);
        s.add(student4);
        System.out.println(s.stream().collect(Collectors.groupingBy(Student::getGrade,Collectors.mapping(Student::getName,Collectors.toList()))));
        //s.stream().collect(Collectors.groupingBy(n->n.getGrade(),List<Student::getName>));
    }
}
