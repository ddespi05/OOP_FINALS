package model;

public class CourseItem {
    private final String courseCode;
    private final int units;

    public CourseItem(String courseCode, int units) {
        if (courseCode == null || courseCode.isBlank()) {
            throw new IllegalArgumentException("Course code cannot be empty.");
        }
        if (units <= 0) {
            throw new IllegalArgumentException("Course units must be greater than zero.");
        }
        this.courseCode = courseCode.trim().toUpperCase();
        this.units = units;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public int getUnits() {
        return units;
    }

    @Override
    public String toString() {
        return courseCode + " (" + units + "u)";
    }
}
