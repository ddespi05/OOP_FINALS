package model;

import contracts.Discountable;

public class InternationalExchangeStudent extends UniversityEntity implements Discountable {
    private String homeUniversity;
    private String visaStatus;
    private double discountAmount = 0.0;

    public InternationalExchangeStudent(String id, String fullName, String homeUniversity, String visaStatus) {
        super(id, fullName);
        this.homeUniversity = homeUniversity;
        this.visaStatus = visaStatus;
    }

    public String getHomeUniversity() {
        return homeUniversity;
    }

    public String getVisaStatus() {
        return visaStatus;
    }

    public void setVisaStatus(String visaStatus) {
        this.visaStatus = visaStatus;
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] Exchange Student " + fullName + " from " + homeUniversity + " (Visa: " + visaStatus + ")");
    }

    @Override
    public void enrollCourse(String courseCode, int units) {
        if (!visaStatus.equalsIgnoreCase("ACTIVE")) {
            System.out.println("[ERROR] Cannot enroll. Visa is not ACTIVE.");
            return;
        }
        courses.add(new CourseItem(courseCode, units));
        System.out.println("[ENROLL] Exchange student enrolled in " + courseCode);
    }

    @Override
    public void dropCourse(String courseCode) {
        boolean removed = courses.removeIf(c -> c.getCourseCode().equalsIgnoreCase(courseCode));
        if (removed) {
            System.out.println("[DROP] Removed " + courseCode + " from exchange record.");
        } else {
            System.out.println("[WARN] Course not found.");
        }
    }

    @Override
    public double calculateAssessment() {
        double adminFee = 5000.0;
        double foreignStudentSurcharge = 7500.0;
        double surchargeAfterDiscount = Math.max(0.0, foreignStudentSurcharge - discountAmount);
        balance = Math.max(0.0, adminFee + surchargeAfterDiscount);
        return balance;
    }

    @Override
    public void applyDiscount(double amount) {
        this.discountAmount = Math.max(0.0, amount);
        System.out.printf("[GRANT] Applied partner MOU discount of PHP %.2f to surcharge.%n", this.discountAmount);
    }

    @Override
    public double getDiscountAmount() {
        return discountAmount;
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== EXCHANGE RECORD: " + fullName + " (" + homeUniversity + ") ===");
        System.out.println("Visa: " + visaStatus + " | Courses: " + courses + " | Due: PHP " + balance);
    }

    @Override
    public void approveClearance() {
        if (balance <= 0 && visaStatus.equalsIgnoreCase("ACTIVE")) {
            cleared = true;
            System.out.println("[CLEARANCE] Exchange student cleared for departure/exams.");
        } else {
            cleared = false;
            System.out.println("[CLEARANCE] HOLD: Check balance or visa status.");
        }
    }

    @Override
    public String getSummaryLine() {
        return "[EXCHANGE] " + id + " - " + fullName + " (" + homeUniversity + ")";
    }
}