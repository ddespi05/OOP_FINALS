package model;

import contracts.StipendEarner;

public class TeachingAssistant extends UniversityEntity implements StipendEarner {
    private String assignedCourse;
    private double monthlyStipend = 18000.0;

    public TeachingAssistant(String id, String fullName, String assignedCourse) {
        super(id, fullName);
        this.assignedCourse = assignedCourse;
    }

    public String getAssignedCourse() {
        return assignedCourse;
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] Teaching Assistant " + fullName + " assigned to assist " + assignedCourse);
    }

    @Override
    public void enrollCourse(String courseCode, int units) {
        courses.add(new CourseItem(courseCode, units));
        System.out.println("[ENROLL] TA " + fullName + " enrolled in " + courseCode);
    }

    @Override
    public void dropCourse(String courseCode) {
        boolean removed = courses.removeIf(c -> c.getCourseCode().equalsIgnoreCase(courseCode));
        if (removed) {
            System.out.println("[DROP] TA dropped " + courseCode);
        } else {
            System.out.println("[WARN] Course not found.");
        }
    }

    @Override
    public double calculateAssessment() {
        double grossTuition = (getTotalUnits() * 2800.0) + 6000.0;
        balance = Math.max(0.0, grossTuition - monthlyStipend);
        return balance;
    }

    @Override
    public void setMonthlyStipend(double stipend) {
        this.monthlyStipend = Math.max(0.0, stipend);
        System.out.println("[PAYROLL] Updated TA stipend to PHP " + this.monthlyStipend);
    }

    @Override
    public double getMonthlyStipend() {
        return monthlyStipend;
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== TA RECORD: " + fullName + " (Assisting: " + assignedCourse + ") ===");
        System.out.println("Enrolled: " + courses + " | Net Ledger: PHP " + balance);
    }

    @Override
    public void approveClearance() {
        if (balance <= 0) {
            cleared = true;
            System.out.println("[CLEARANCE] TA " + fullName + " cleared.");
        } else {
            cleared = false;
            System.out.println("[CLEARANCE] HOLD: TA owes PHP " + balance);
        }
    }

    @Override
    public String getSummaryLine() {
        return "[TA] " + id + " - " + fullName + " (Assisting: " + assignedCourse + ")";
    }
}