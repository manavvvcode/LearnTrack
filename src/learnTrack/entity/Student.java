package learnTrack.entity;

import java.util.List;

public class Student extends Person {
    private List<String> course;
    private String email;
    private boolean isActive;

    Student() {
        super();
        //default of child class
    }

    public Student(String firstName, String lastName, List<String> course, String email, boolean isActive, String id) {
        super(firstName, lastName, id);
        this.course = course;
        this.email = email;
        this.isActive = isActive;
    }

    public List<String> getCourse() {
        return course;
    }

    public void setCourse(List<String> course) {
        this.course = course;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }
}
