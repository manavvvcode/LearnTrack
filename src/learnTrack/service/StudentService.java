package learnTrack.service;

import learnTrack.entity.Student;
import learnTrack.exception.EntityNotFoundException;

import java.util.ArrayList;
import java.util.Objects;

public class StudentService {

    public static void addStudent(Student s, ArrayList<Student> a) {
        a.add(s);
    }

    public static void deleteStudent(String id, ArrayList<Student> a) {
        for (Student x : a) {
            if (x.getId().equals(id)) x.setActive(false);
        }
    }

    public static void updateStudent(String id, ArrayList<Student> a, String email) {
        for (Student x : a) {
            if (x.getId().equals(id)) x.setEmail(email);
        }
    }

    //method overloading
    public static void updateStudent(String id, ArrayList<Student> a, String firstName, String lastName) {
        for (Student x : a) {
            if (x.getId().equals(id)) {
                x.setFirstName(firstName);
                x.setLastName(lastName);
            }
        }

    }

    public static void listStudent(ArrayList<Student> a) {
        int count = 1;
        for (Student x : a) {
            System.out.println(count);
            System.out.println("Id - " + x.getId());
            System.out.println("Name - " + x.getFirstName() + " " + x.getLastName());
            System.out.println("Batch - " + x.getCourse());
            System.out.println("Email - " + x.getEmail());
            count++;
        }
    }

    public static void findStudentById(ArrayList<Student> a, String id) throws EntityNotFoundException {
        for (Student x : a) {
            if (x.getId().equals(id)) {
                System.out.println("Id - " + x.getId());
                System.out.println("Name - " + x.getFirstName() + " " + x.getLastName());
                System.out.println("Batch - " + x.getCourse());
                System.out.println("Email - " + x.getEmail());
                return;
            }
        }
        throw new EntityNotFoundException("student not found with " + id + " id.");
    }
}
