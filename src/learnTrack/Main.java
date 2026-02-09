package learnTrack;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import learnTrack.entity.Course;
import learnTrack.entity.Enrollment;
import learnTrack.entity.Student;
import learnTrack.exception.EntityNotFoundException;
import learnTrack.exception.InvalidInput;
import learnTrack.service.CourseService;
import learnTrack.service.EnrollmentService;
import learnTrack.service.StudentService;
import learnTrack.util.otherUtilities;
import learnTrack.util.IdGenerator;

public class Main {
    public static void main(String[] args) {
        ArrayList<Student> arrStu = new ArrayList<>();
        ArrayList<Course> arrCrs = new ArrayList<>();
        ArrayList<Enrollment> arrEnrlmnt = new ArrayList<>();
        //adding students
        Student s1 = new Student(
                "Aman", "Sharma",
                List.of("Maths", "Science"),
                "aman@gmail.com",
                true,
                "S101"
        );

        Student s2 = new Student(
                "Riya", "Verma",
                List.of("Geography", "Biology"),
                "riya@gmail.com",
                true,
                "S102"
        );

        Student s3 = new Student(
                "Karan", "Mehta",
                List.of("Maths", "Biology"),
                "karan@gmail.com",
                false,
                "S103"
        );

        Student s4 = new Student(
                "Neha", "Gupta",
                List.of("Science", "Geography"),
                "neha@gmail.com",
                true,
                "S104"
        );

        Student s5 = new Student(
                "Arjun", "Singh",
                List.of("Maths", "Science", "Biology"),
                "arjun@gmail.com",
                false,
                "S105"
        );

        Student s6 = new Student(
                "Pooja", "Kapoor",
                List.of("Geography"),
                "pooja@gmail.com",
                true,
                "S106"
        );

        //adding courses
        Course maths = new Course(
                "C101",
                "Maths",
                true,
                "Fundamentals of algebra, geometry, and problem solving",
                12
        );

        Course science = new Course(
                "C102",
                "Science",
                true,
                "Basic concepts of physics, chemistry, and experiments",
                10
        );

        Course geography = new Course(
                "C103",
                "Geography",
                true,
                "Study of earth, maps, climate, and human geography",
                8
        );

        Course biology = new Course(
                "C104",
                "Biology",
                false,   // marking one inactive (optional, realistic)
                "Introduction to living organisms and life processes",
                9
        );

        Enrollment e1 = new Enrollment(
                "E201",
                "C101",   // Maths
                "S101",
                "2024-01-10",
                "ACTIVE"
        );

        Enrollment e2 = new Enrollment(
                "E202",
                "C102",   // Science
                "S101",
                "2024-01-10",
                "ACTIVE"
        );

        Enrollment e3 = new Enrollment(
                "E203",
                "C103",   // Geography
                "S102",
                "2024-01-12",
                "ACTIVE"
        );

        Enrollment e4 = new Enrollment(
                "E204",
                "C104",   // Biology
                "S102",
                "2024-01-12",
                "ACTIVE"
        );

        Enrollment e5 = new Enrollment(
                "E205",
                "C101",   // Maths
                "S103",
                "2024-01-15",
                "INACTIVE"
        );

        Enrollment e6 = new Enrollment(
                "E206",
                "C104",   // Biology
                "S103",
                "2024-01-15",
                "INACTIVE"
        );

        Enrollment e7 = new Enrollment(
                "E207",
                "C102",   // Science
                "S104",
                "2024-01-18",
                "ACTIVE"
        );

        Enrollment e8 = new Enrollment(
                "E208",
                "C103",   // Geography
                "S104",
                "2024-01-18",
                "ACTIVE"
        );

        Enrollment e9 = new Enrollment(
                "E209",
                "C101",   // Maths
                "S105",
                "2024-01-20",
                "INACTIVE"
        );

        Enrollment e10 = new Enrollment(
                "E210",
                "C102",   // Science
                "S105",
                "2024-01-20",
                "INACTIVE"
        );

        Enrollment e11 = new Enrollment(
                "E211",
                "C104",   // Biology
                "S105",
                "2024-01-20",
                "INACTIVE"
        );

        Enrollment e12 = new Enrollment(
                "E212",
                "C103",   // Geography
                "S106",
                "2024-01-22",
                "ACTIVE"
        );


        //adding students to list
        StudentService.addStudent(s1, arrStu);
        StudentService.addStudent(s2, arrStu);
        StudentService.addStudent(s3, arrStu);
        StudentService.addStudent(s4, arrStu);
        StudentService.addStudent(s5, arrStu);
        StudentService.addStudent(s6, arrStu);

        //adding courses to list
        CourseService.addCourse(maths, arrCrs);
        CourseService.addCourse(biology, arrCrs);
        CourseService.addCourse(geography, arrCrs);
        CourseService.addCourse(science, arrCrs);

        //adding enrollments to list
        EnrollmentService.enrollStudent(e1, arrEnrlmnt);
        EnrollmentService.enrollStudent(e2, arrEnrlmnt);
        EnrollmentService.enrollStudent(e3, arrEnrlmnt);
        EnrollmentService.enrollStudent(e4, arrEnrlmnt);
        EnrollmentService.enrollStudent(e5, arrEnrlmnt);
        EnrollmentService.enrollStudent(e6, arrEnrlmnt);
        EnrollmentService.enrollStudent(e7, arrEnrlmnt);
        EnrollmentService.enrollStudent(e8, arrEnrlmnt);
        EnrollmentService.enrollStudent(e9, arrEnrlmnt);
        EnrollmentService.enrollStudent(e10, arrEnrlmnt);
        EnrollmentService.enrollStudent(e11, arrEnrlmnt);
        EnrollmentService.enrollStudent(e12, arrEnrlmnt);

        boolean flag = true;
        boolean innerFlag = true;
        Scanner x = new Scanner(System.in);

        while (flag) {
            System.out.println("welcome to Learn Track");
            System.out.println("choose your option - ");
            System.out.println("PRESS 1 for Student Management");
            System.out.println("PRESS 2 for Course Management");
            System.out.println("PRESS 3 for Enrollment Management");
            System.out.println("PRESS 4 for exit");
            int n = -1;
            try {
                n = otherUtilities.validateInput(x);
                switch (n) {
                    case 1: {
                        while (innerFlag) {
                            System.out.println("PRESS 1 to add a student");
                            System.out.println("PRESS 2 to delete student");
                            System.out.println("PRESS 3 to view all student");
                            System.out.println("PRESS 4 to search student by id");
                            System.out.println("PRESS 5 to update student's name");
                            System.out.println("PRESS 6 to update student's email");
                            System.out.println("PRESS 7 to exit");
                            int n1 = x.nextInt();
                            x.nextLine();
                            switch (n1) {
                                case 1: {
                                    System.out.print("enter first name - ");
                                    String firstName = x.nextLine();
                                    System.out.print("enter last name - ");
                                    String secondName = x.nextLine();
                                    System.out.print("enter course you want to enroll - ");
                                    String course = x.nextLine();
                                    System.out.print("enter email - ");
                                    String email = x.nextLine();
                                    System.out.print("enter isActive status - ");
                                    boolean isActive = x.nextBoolean();
                                    x.nextLine();
                                    String prevId = arrStu.get(arrStu.size() - 1).getId();
                                    StudentService.addStudent(new Student(firstName, secondName, otherUtilities.courses(course), email, isActive, IdGenerator.generateId(prevId)), arrStu);
                                    System.out.println("Student added");
                                    System.out.println("-------------------------------x-------------------------------");
                                    break;
                                }
                                case 2: {
                                    System.out.println("Enter student id you want to delete");
                                    String id = x.nextLine();
                                    StudentService.deleteStudent(id, arrStu);
                                    System.out.println("Student deleted");
                                    System.out.println("-------------------------------x-------------------------------");
                                    break;
                                }
                                case 3: {
                                    System.out.println("Here is the list of students");
                                    StudentService.listStudent(arrStu);
                                    System.out.println();
                                    System.out.println("-------------------------------x-------------------------------");
                                    break;
                                }
                                case 4: {
                                    System.out.println("Enter student id you want to view");
                                    String id = x.nextLine();
                                    System.out.println("Here is the student you want to view-");
                                    try {
                                        StudentService.findStudentById(arrStu, id);
                                    } catch (EntityNotFoundException e) {
                                        System.out.println(e.getMessage());
                                    }
                                    System.out.println("-------------------------------x-------------------------------");
                                    break;
                                }
                                case 5: {
                                    System.out.println("Enter student id you want to update");
                                    String id = x.nextLine();
                                    System.out.println("Enter first name to update");
                                    String firstName = x.nextLine();
                                    System.out.println("Enter last name to update");
                                    String lastName = x.nextLine();
                                    if (firstName != null && lastName != null) {
                                        StudentService.updateStudent(id, arrStu, firstName, lastName);
                                    } else {
                                        System.out.println("invalid inputs");
                                    }
                                    System.out.println("Student's name updated");
                                    System.out.println("-------------------------------x-------------------------------");
                                    break;
                                }
                                case 6: {
                                    System.out.println("Enter student id you want to update");
                                    String id = x.nextLine();
                                    System.out.println("Enter email to update");
                                    String email = x.nextLine();
                                    if (email != null) {
                                        StudentService.updateStudent(id, arrStu, email);
                                    } else {
                                        System.out.println("invalid inputs");
                                    }
                                    System.out.println("Student's email updated");
                                    System.out.println("-------------------------------x-------------------------------");
                                    break;
                                }
                                case 7: {
                                    innerFlag = false;
                                    break;
                                }
                                default: {
                                    System.out.println("Invalid option");
                                }
                            }
                        }
                        break;
                    }
                    case 2: {
                        while (innerFlag) {
                            System.out.println("PRESS 1 to add a course");
                            System.out.println("PRESS 2 to delete a course");
                            System.out.println("PRESS 3 to view all courses");
                            System.out.println("PRESS 4 to search course by id");
                            System.out.println("PRESS 5 to update course");
                            System.out.println("PRESS 6 to exit");
                            int n1 = x.nextInt();
                            x.nextLine();
                            switch (n1) {
                                case 1: {
                                    System.out.print("enter course name - ");
                                    String courseName = x.nextLine();
                                    System.out.print("enter course description - ");
                                    String crsDesc = x.nextLine();
                                    System.out.print("enter course duration in weeks - ");
                                    int duration = x.nextInt();
                                    x.nextLine();
                                    System.out.print("enter isActive status - ");
                                    boolean isActive = x.nextBoolean();
                                    x.nextLine();
                                    String prevId = arrCrs.get(arrCrs.size() - 1).getId();
                                    CourseService.addCourse(new Course(IdGenerator.generateId(prevId), courseName, isActive, crsDesc, duration), arrCrs);
                                    System.out.println("Course added");
                                    System.out.println("-------------------------------x-------------------------------");
                                    break;
                                }
                                case 2: {
                                    System.out.println("Enter course id you want to delete");
                                    String id = x.nextLine();
                                    StudentService.deleteStudent(id, arrStu);
                                    System.out.println("Student deleted");
                                    System.out.println("-------------------------------x-------------------------------");
                                    break;
                                }
                                case 3: {
                                    System.out.println("Here is the list of courses");
                                    CourseService.listCourse(arrCrs);
                                    System.out.println();
                                    System.out.println("-------------------------------x-------------------------------");
                                    break;
                                }
                                case 4: {
                                    System.out.println("Enter course id you want to view");
                                    String id = x.nextLine();
                                    System.out.println("Here is the course you want to view-");
                                    try {
                                        CourseService.courseById(arrCrs, id);
                                    } catch (EntityNotFoundException e) {
                                        System.out.println(e.getMessage());
                                    }
                                    System.out.println("-------------------------------x-------------------------------");
                                    break;
                                }
                                case 5: {
                                    System.out.println("Enter course id you want to update");
                                    String id = x.nextLine();
                                    System.out.println("Enter description to update");
                                    String desc = x.nextLine();
                                    if (desc != null) {
                                        try {
                                            CourseService.updateCourse(id, arrCrs, desc);
                                        } catch (EntityNotFoundException e) {
                                            System.out.println(e.getMessage());
                                        }
                                    } else {
                                        System.out.println("invalid inputs");
                                    }
                                    System.out.println("course description is updated");
                                    System.out.println("-------------------------------x-------------------------------");
                                    break;
                                }
                                case 6: {
                                    innerFlag = false;
                                    break;
                                }
                                default: {
                                    System.out.println("invalid option");
                                }
                            }
                        }
                        break;
                    }
                    case 3: {
                        while (innerFlag) {
                            System.out.println("PRESS 1 to add an enrollment");
                            System.out.println("PRESS 2 to list enrollment by student ID");
                            System.out.println("PRESS 3 to mark status of enrollment");
                            System.out.println("PRESS 4 to exit");
                            int n1 = x.nextInt();
                            x.nextLine();
                            switch (n1) {
                                case 1: {
                                    System.out.println("Enter Student ID");
                                    String Sid = x.nextLine();
                                    System.out.println("Enter Course ID");
                                    String Cid = x.nextLine();
                                    System.out.println("Enter enrollment date");
                                    String enrollmentDate = x.nextLine();
                                    System.out.println("Enter enrollment status");
                                    String status = x.nextLine();
                                    String prevId = arrEnrlmnt.get(arrEnrlmnt.size() - 1).getId();
                                    try {
                                        EnrollmentService.addEnrollments(arrEnrlmnt, arrCrs, new Enrollment(IdGenerator.generateId(prevId), Cid, Sid, enrollmentDate, status));
                                    } catch (EntityNotFoundException e) {
                                        System.out.println(e.getMessage());
                                    }
                                    System.out.println("enrollment added");
                                    System.out.println("-------------------------------x-------------------------------");
                                    break;
                                }
                                case 2: {
                                    System.out.println("Enter student ID");
                                    String id = x.nextLine();
                                    System.out.println("Here is the list of enrollments for student ID " + id);
                                    try {
                                        EnrollmentService.listEnrollmentByS_Id(arrEnrlmnt, id);
                                    } catch (EntityNotFoundException e) {
                                        System.out.println(e.getMessage());
                                    }
                                    System.out.println("-------------------------------x-------------------------------");
                                    break;
                                }
                                case 3: {
                                    System.out.println("Enter enrollment id to set status");
                                    String id = x.nextLine();
                                    System.out.println("Enter status to update");
                                    String status = x.nextLine();
                                    try {
                                        EnrollmentService.markEnrollment(id, status, arrEnrlmnt);
                                    } catch (EntityNotFoundException e) {
                                        System.out.println(e.getMessage());
                                    }
                                    System.out.println("enrollment status marked successfully");
                                    System.out.println("-------------------------------x-------------------------------");
                                    break;
                                }
                                case 4: {
                                    innerFlag = false;
                                    break;
                                }
                                default: {
                                    System.out.println("invalid option");
                                }
                            }
                        }
                        break;
                    }
                    case 4: {
                        flag = false;
                        break;
                    }
                    default: {
                        System.out.println("invalid option");
                    }
                }
            } catch (InvalidInput e) {
                System.out.println(e.getMessage());
            }

        }
    }
}
