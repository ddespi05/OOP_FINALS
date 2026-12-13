package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class UniversityEntity {
    protected final String id;
    protected String fullName;
    protected final List<CourseItem> courses;
    protected double balance;
    protected boolean cleared;

    public UniversityEntity(String id, String fullName) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ID cannot be empty.");
        }
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Full name cannot be empty.");
        }
        this.id = id.trim();
        this.fullName = fullName.trim();
        this.courses = new ArrayList<>();
        this.balance = 0.0;
        this.cleared = false;
    }

    public String getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Full name cannot be empty.");
        }
        this.fullName = fullName.trim();
    }

    public List<CourseItem> getCourses() {
        return Collections.unmodifiableList(courses);
    }

    public double getBalance() {
        return balance;
    }

    public boolean isCleared() {
        return cleared;
    }

    public int getTotalUnits() {
        int sum = 0;
        for (CourseItem item : courses) {
            sum += item.getUnits();
        }
        return sum;
    }

    public void processPayment(double amount) {
        if (amount <= 0) {
            System.out.println("[ERROR] Invalid payment amount.");
            return;
        }
        balance = Math.max(0.0, balance - amount);
        System.out.printf("[BILLING] Payment of PHP %.2f received. Remaining balance: PHP %.2f%n", amount, balance);
    }

    public abstract void registerToSystem();
    public abstract void enrollCourse(String courseCode, int units);
    public abstract void dropCourse(String courseCode);
    public abstract double calculateAssessment();
    public abstract void issueTranscriptOrRecord();
    public abstract void approveClearance();
    public abstract String getSummaryLine();
}