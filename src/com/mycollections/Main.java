/**
 * Java program to use Comparator to sort a queue.
 */

package com.mycollections;

import java.util.*;

/**
 * Main class.
 */
public class Main {

    // Main method to run java program.
    public static void main(String[] args) {

        // Creating a queue of Student
        Queue<Student> queue = new LinkedList<>();

        // Creating students

        Student s = new Student(1234L, "Mandy");
        Student s1 = new Student(12L, "Sandy");
        Student s2 = new Student(13L, "Wendy");
        Student s3 = new Student(3L, "Dan");
        Student s4 = new Student(1L, "Bob");
        Student s5 = new Student(19L, "Jack");

        // Adding element to the queue
        queue.add(s);
        queue.add(s1);
        queue.add(s2);
        queue.add(s3);
        queue.add(s4);
        queue.add(s5);

        // Printing queue
        System.out.println(queue);

    }
}

/**
 * Student class
 */
class Student extends StudentComparator{

    // Fields of the class.
    String name;
    long id;

    public Student(long id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return id == student.id && Objects.equals(name, student.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return "Student: " + name +
                ", " + id;
    }
}

class StudentComparator implements Comparator<Student> {

    // Sorting in ascending order
    @Override
    public int compare(Student student1, Student student2) {
        if (student1.id > student2.id) {
            return 1;
        } else if (student1.id < student2.id){
            return -1;
        } else {
            return 0;
        }
    }
}