package learnTrack.service;

import learnTrack.entity.Course;
import learnTrack.exception.EntityNotFoundException;

import java.util.ArrayList;

public class CourseService {

    public static void addCourse(Course s, ArrayList<Course> a) {
        a.add(s);
    }

    public static void deleteCourse(String id, ArrayList<Course> c) throws EntityNotFoundException {
        for (Course x : c) {
            if (x.getId().equals(id)) {x.setActive(false);return;}
        }
        throw new EntityNotFoundException("ID not found");
    }

    public static void updateCourse(String id, ArrayList<Course> c, String description) throws EntityNotFoundException {
        for (Course x : c) {
            if (x.getId().equals(id)) {
                x.setDescription(description);
                return;
            }
        }
        throw new EntityNotFoundException("ID not found");
    }

    //method overloading(not using method for UI)
    public static void updateCourse(Course s, String name, int duration) {
        s.setCourseName(name);
        s.setDurationInWeeks(duration);
    }

    public static void listCourse(ArrayList<Course> a) {
        int count = 1;
        for (Course x : a) {
            System.out.println(count);
            System.out.println("Id - " + x.getId());
            System.out.println("Course name - " + x.getCourseName());
            System.out.println("Desciption - " + x.getDescription());
            System.out.println("Status - " + x.isActive());
            count++;
        }
    }

    public static void courseById(ArrayList<Course> a, String id) throws EntityNotFoundException {
        for (Course x : a) {
            if (x.getId().equals(id)) {
                System.out.println("Id - " + x.getId());
                System.out.println("Course name - " + x.getCourseName());
                System.out.println("Desciption - " + x.getDescription());
                System.out.println("Status - " + x.isActive());
                return;
            }
        }
        throw new EntityNotFoundException("Course not found with " + id + " id");
    }
}
