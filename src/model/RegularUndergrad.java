package model;

import contracts.Discountable;

public class RegularUndergrad extends UniversityEntity implements Discountable {
    private String program;
    private double discountAmount = 0.0;

    public RegularUndergrad(String id, String fullName, String program) {
        super(id, fullName);
        this.program = program;
    }

    public String getProgram() {
        return program;
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] Undergrad " + fullName + " (" + id + ") registered under " + program);
    }

    @Override
    public void enrollCourse(String courseCode, int units) {
        if (getTotalUnits() + units > 24) {
            System.out.println("[ERROR] Max unit load (24) exceeded for " + fullName);
            return;
        }
        courses.add(new CourseItem(courseCode, units));
        System.out.println("[ENROLL] Added " + courseCode + " to " + fullName);
    }

    @Override
    public void dropCourse(String courseCode) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getCourseCode().equalsIgnoreCase(courseCode)) {
                courses.remove(i);
                System.out.println("[DROP] Dropped " + courseCode + " for " + fullName);
                return;
            }
        }
        System.out.println("[WARN] Course not found.");
    }

    @Override
    public double calculateAssessment() {
        double ratePerUnit = 1500.0;
        double miscFee = 4500.0;
        double gross = (getTotalUnits() * ratePerUnit) + miscFee;
        balance = Math.max(0.0, gross - discountAmount);
        return balance;
    }

    @Override
    public void applyDiscount(double amount) {
        this.discountAmount = Math.max(0.0, amount);
        System.out.printf("[GRANT] Applied discount of PHP %.2f to %s%n", this.discountAmount, fullName);
    }

    @Override
    public double getDiscountAmount() {
        return discountAmount;
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== OFFICIAL RECORD: " + fullName + " [" + id + "] ===");
        System.out.println("Program: " + program + " | Units: " + getTotalUnits());
        System.out.println("Courses: " + courses);
        System.out.println("Current Balance: PHP " + balance);
    }

    @Override
    public void approveClearance() {
        if (balance <= 0) {
            cleared = true;
            System.out.println("[CLEARANCE] " + fullName + " is CLEARED for exams.");
        } else {
            cleared = false;
            System.out.println("[CLEARANCE] HOLD: " + fullName + " still owes PHP " + balance);
        }
    }

    @Override
    public String getSummaryLine() {
        return "[UNDERGRAD] " + id + " - " + fullName + " (" + program + ")";
    }
}