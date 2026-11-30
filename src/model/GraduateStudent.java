package model;

import contracts.GrantEligible;

public class GraduateStudent extends UniversityEntity implements GrantEligible {
    private String thesisTopic;
    private double researchGrant = 0.0;

    public GraduateStudent(String id, String fullName, String thesisTopic) {
        super(id, fullName);
        this.thesisTopic = thesisTopic;
    }

    public String getThesisTopic() {
        return thesisTopic;
    }

    public void setThesisTopic(String thesisTopic) {
        this.thesisTopic = thesisTopic;
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] Grad Student " + fullName + " (" + id + ") | Thesis: " + thesisTopic);
    }

    @Override
    public void enrollCourse(String courseCode, int units) {
        if (getTotalUnits() + units > 12) {
            System.out.println("[ERROR] Grad max unit load (12) exceeded for " + fullName);
            return;
        }
        courses.add(new CourseItem(courseCode, units));
        System.out.println("[ENROLL] Added grad course " + courseCode + " to " + fullName);
    }

    @Override
    public void dropCourse(String courseCode) {
        boolean removed = courses.removeIf(c -> c.getCourseCode().equalsIgnoreCase(courseCode));
        if (removed) {
            System.out.println("[DROP] Dropped grad course " + courseCode);
        } else {
            System.out.println("[WARN] Course not found.");
        }
    }

    @Override
    public double calculateAssessment() {
        double ratePerUnit = 2800.0;
        double labAndLibraryFee = 6000.0;
        double gross = (getTotalUnits() * ratePerUnit) + labAndLibraryFee;
        balance = gross - researchGrant;
        if (balance < 0) {
            balance = 0;
        }
        return balance;
    }

    @Override
    public void applyGrant(double amount) {
        this.researchGrant = amount;
        System.out.println("[GRANT] Applied research grant of PHP " + amount + " to " + fullName);
    }

    @Override
    public double getGrantAmount() {
        return researchGrant;
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== GRADUATE RECORD: " + fullName + " [" + id + "] ===");
        System.out.println("Thesis: " + thesisTopic + " | Units: " + getTotalUnits());
        System.out.println("Courses: " + courses);
        System.out.println("Current Balance: PHP " + balance);
    }

    @Override
    public void approveClearance() {
        if (balance <= 0) {
            cleared = true;
            System.out.println("[CLEARANCE] Grad student " + fullName + " is CLEARED.");
        } else {
            cleared = false;
            System.out.println("[CLEARANCE] HOLD: Balance remaining PHP " + balance);
        }
    }

    @Override
    public String getSummaryLine() {
        return "[GRAD] " + id + " - " + fullName + " (Thesis: " + thesisTopic + ")";
    }
}