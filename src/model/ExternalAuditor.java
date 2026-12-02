package model;

import contracts.Discountable;

public class ExternalAuditor extends UniversityEntity implements Discountable {
    private String organization;
    private double discountRate = 0.0;

    public ExternalAuditor(String id, String fullName, String organization) {
        super(id, fullName);
        this.organization = organization;
    }

    public String getOrganization() {
        return organization;
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] External Auditor " + fullName + " from " + organization);
    }

    @Override
    public void enrollCourse(String courseCode, int units) {
        courses.add(new CourseItem(courseCode, units));
        System.out.println("[AUDIT] Added " + courseCode + " to audit list.");
    }

    @Override
    public void dropCourse(String courseCode) {
        boolean removed = courses.removeIf(c -> c.getCourseCode().equalsIgnoreCase(courseCode));
        if (removed) {
            System.out.println("[AUDIT] Removed " + courseCode);
        } else {
            System.out.println("[WARN] Course not found.");
        }
    }

    @Override
    public double calculateAssessment() {
        double gross = courses.size() * 2000.0;
        balance = gross - (gross * discountRate);
        return balance;
    }

    @Override
    public void applyDiscount(double rate) {
        this.discountRate = rate;
        System.out.println("[BILLING] Corporate partner discount applied.");
    }

    @Override
    public double getDiscountRate() {
        return discountRate;
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== CERTIFICATE OF ATTENDANCE (NO CREDIT): " + fullName + " ===");
        System.out.println("Audited Courses: " + courses);
    }

    @Override
    public void approveClearance() {
        System.out.println("[CLEARANCE] Library/Campus pass " + (balance <= 0 ? "ACTIVE" : "SUSPENDED"));
    }

    @Override
    public String getSummaryLine() {
        return "[AUDITOR] " + id + " - " + fullName + " (" + organization + ")";
    }
}