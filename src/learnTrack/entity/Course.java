package learnTrack.entity;

public class Course {
    private String id;
    private String courseName;
    private boolean isActive;
    private String description;
    private int durationInWeeks;

    public Course(String id, String courseName, boolean isActive, String description, int durationInWeeks) {
        this.id = id;
        this.courseName = courseName;
        this.isActive = isActive;
        this.description = description;
        this.durationInWeeks = durationInWeeks;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getDurationInWeeks() {
        return durationInWeeks;
    }

    public void setDurationInWeeks(int durationInWeeks) {
        this.durationInWeeks = durationInWeeks;
    }
}
