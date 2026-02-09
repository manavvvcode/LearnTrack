package learnTrack.service;

import learnTrack.entity.Course;
import learnTrack.entity.Enrollment;
import learnTrack.exception.EntityNotFoundException;
import learnTrack.exception.InvalidInput;

import java.util.ArrayList;
import java.util.function.Consumer;

public class EnrollmentService {

    public static void addEnrollments(ArrayList<Enrollment> es, ArrayList<Course> c, Enrollment e) throws EntityNotFoundException {
        for (Course x : c) {
            if (e.getCourseId().equals(x.getId())) {
                es.add(e);
                return;
            }
        }
        throw new EntityNotFoundException("invalid course ID");
    }

    public static void listEnrollmentByS_Id(ArrayList<Enrollment> e, String id) throws EntityNotFoundException {
        int count = 1;
        for (Enrollment x : e) {
            if (x.getStudentId().equals(id)) {
                System.out.println(count);
                System.out.println("Enrollment Id - " + x.getId());
                System.out.println("Enrollment Date - " + x.getEnrollmentDate());
                System.out.println("Course Id - " + x.getCourseId());
                System.out.println("Enrollment Status - " + x.getStatus());
                count++;
            }
        }
        throw new EntityNotFoundException("student not found with " + id + " id.");
    }

    public static void markEnrollment(String id, String status, ArrayList<Enrollment> e) throws EntityNotFoundException {
        for (Enrollment x : e) {
            if (x.getId().equals(id)) {
                x.setStatus(status);
                return;
            }
        }
        throw new EntityNotFoundException("enrollment ID not found");
    }

    public static void enrollStudent(Enrollment e, ArrayList<Enrollment> es) {
        es.add(e);
    }

}
