package controller;

import contracts.Discountable;
import contracts.GrantEligible;
import contracts.StipendEarner;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import model.ExternalAuditor;
import model.GraduateStudent;
import model.InternationalExchangeStudent;
import model.RegularUndergrad;
import model.TeachingAssistant;
import model.UniversityEntity;

public class Main {
    private static final List<UniversityEntity> database = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        seedInitialRecords();

        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> listAllRecords();
                case "2" -> registerNewPerson();
                case "3" -> enrollCourseForEntity();
                case "4" -> assessAndApplyGrantOrDiscount();
                case "5" -> payBalance();
                case "6" -> viewRecordAndClearance();
                case "7" -> specialAdminUpdate();
                case "0" -> {
                    running = false;
                    System.out.println("Shutting down University System...");
                }
                default -> System.out.println("[ERROR] Invalid option. Please choose 0-7.");
            }
        }

        scanner.close();
    }

    private static void seedInitialRecords() {
        database.add(new RegularUndergrad("2026-001", "Maria Santos", "BS Information Technology"));
        database.add(new GraduateStudent("2026-002", "Juan Dela Cruz", "AI in Distributed Systems"));
        database.add(new InternationalExchangeStudent("2026-003", "Kenji Takahashi", "Tokyo Tech", "ACTIVE"));
        database.add(new TeachingAssistant("2026-004", "Elena Reyes", "CS101 - Intro to Programming"));
        database.add(new ExternalAuditor("2026-005", "Carlos Mendoza", "Department of Science and Tech"));
    }

    private static void printMenu() {
        System.out.println("\n=======================================================");
        System.out.println("      UNIVERSITY ENROLLMENT & BILLING SYSTEM (OOP)     ");
        System.out.println("=======================================================");
        System.out.println("1. List All Registered Records");
        System.out.println("2. Register New Person");
        System.out.println("3. Enroll Course");
        System.out.println("4. Assess Tuition / Billing & Apply Grant/Discount");
        System.out.println("5. Process Payment");
        System.out.println("6. View Official Record & Check Clearance");
        System.out.println("7. Special Administrative Update");
        System.out.println("0. Exit System");
        System.out.print("Select option: ");
    }

    private static void listAllRecords() {
        if (database.isEmpty()) {
            System.out.println("[INFO] No records found.");
            return;
        }
        for (int i = 0; i < database.size(); i++) {
            UniversityEntity entity = database.get(i);
            System.out.println(i + ": " + entity.getSummaryLine());
        }
    }

    private static void registerNewPerson() {
        System.out.print("Type (1=Undergrad, 2=Grad, 3=Exchange, 4=TA, 5=Auditor): ");
        String type = scanner.nextLine().trim();

        System.out.print("Enter ID: ");
        String id = scanner.nextLine().trim();

        System.out.print("Enter Full Name: ");
        String name = scanner.nextLine().trim();

        try {
            UniversityEntity created = switch (type) {
                case "1" -> {
                    System.out.print("Enter Degree Program: ");
                    String prog = scanner.nextLine().trim();
                    yield new RegularUndergrad(id, name, prog);
                }
                case "2" -> {
                    System.out.print("Enter Thesis Topic: ");
                    String topic = scanner.nextLine().trim();
                    yield new GraduateStudent(id, name, topic);
                }
                case "3" -> {
                    System.out.print("Enter Home University: ");
                    String uni = scanner.nextLine().trim();
                    System.out.print("Enter Visa Status (ACTIVE/EXPIRED): ");
                    String visa = scanner.nextLine().trim();
                    yield new InternationalExchangeStudent(id, name, uni, visa);
                }
                case "4" -> {
                    System.out.print("Enter Assigned Course to Assist: ");
                    String course = scanner.nextLine().trim();
                    yield new TeachingAssistant(id, name, course);
                }
                case "5" -> {
                    System.out.print("Enter External Organization: ");
                    String org = scanner.nextLine().trim();
                    yield new ExternalAuditor(id, name, org);
                }
                default -> {
                    System.out.println("[ERROR] Unknown entity type.");
                    yield null;
                }
            };

            if (created != null) {
                created.registerToSystem();
                database.add(created);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }

    private static void enrollCourseForEntity() {
        UniversityEntity entity = selectEntity();
        if (entity == null) return;

        System.out.print("Course Code (e.g., IT202): ");
        String code = scanner.nextLine().trim();

        Integer units = readInt("Units: ");
        if (units == null) return;

        entity.enrollCourse(code, units);
    }

    private static void assessAndApplyGrantOrDiscount() {
        UniversityEntity entity = selectEntity();
        if (entity == null) return;

        double initialAmount = entity.calculateAssessment();
        System.out.printf("[ASSESSMENT] Computed Amount: PHP %.2f%n", initialAmount);

        System.out.print("Apply Grant/Discount? (y/n): ");
        if (!scanner.nextLine().trim().equalsIgnoreCase("y")) {
            return;
        }

        if (entity instanceof GrantEligible grantEligible) {
            Double amount = readDouble("Enter grant amount (PHP): ");
            if (amount == null) return;
            grantEligible.applyGrant(amount);
            System.out.printf("[ASSESSMENT] Updated Amount: PHP %.2f%n", entity.calculateAssessment());
        } else if (entity instanceof Discountable discountable) {
            Double rate = readDouble("Enter discount rate (e.g., 0.20 for 20%): ");
            if (rate == null) return;
            discountable.applyDiscount(rate);
            System.out.printf("[ASSESSMENT] Updated Amount: PHP %.2f%n", entity.calculateAssessment());
        } else {
            System.out.println("[INFO] This record is not eligible for grants or discounts.");
        }
    }

    private static void payBalance() {
        UniversityEntity entity = selectEntity();
        if (entity == null) return;

        Double amount = readDouble("Enter Payment Amount (PHP): ");
        if (amount == null) return;

        entity.processPayment(amount);
    }

    private static void viewRecordAndClearance() {
        UniversityEntity entity = selectEntity();
        if (entity == null) return;

        entity.issueTranscriptOrRecord();
        entity.approveClearance();
    }

    private static void specialAdminUpdate() {
        UniversityEntity target = selectEntity();
        if (target == null) return;

        System.out.println("1. Update Thesis Topic (Grad Only)");
        System.out.println("2. Update Visa Status (Exchange Only)");
        System.out.println("3. Update Stipend Amount (StipendEarner / TA)");
        System.out.print("Select update: ");
        String sub = scanner.nextLine().trim();

        switch (sub) {
            case "1" -> {
                if (target instanceof GraduateStudent grad) {
                    System.out.print("New Thesis Topic: ");
                    grad.setThesisTopic(scanner.nextLine().trim());
                    System.out.println("[OK] Thesis topic updated.");
                } else {
                    System.out.println("[ERROR] Selected record is not a GraduateStudent.");
                }
            }
            case "2" -> {
                if (target instanceof InternationalExchangeStudent ex) {
                    System.out.print("New Visa Status: ");
                    ex.setVisaStatus(scanner.nextLine().trim());
                    System.out.println("[OK] Visa status updated.");
                } else {
                    System.out.println("[ERROR] Selected record is not an InternationalExchangeStudent.");
                }
            }
            case "3" -> {
                if (target instanceof StipendEarner earner) {
                    Double stipend = readDouble("New Monthly Stipend (PHP): ");
                    if (stipend == null) return;
                    earner.setMonthlyStipend(stipend);
                    System.out.println("[OK] Stipend updated.");
                } else {
                    System.out.println("[ERROR] Selected record is not a StipendEarner.");
                }
            }
            default -> System.out.println("[ERROR] Invalid update option.");
        }
    }

    private static UniversityEntity selectEntity() {
        if (database.isEmpty()) {
            System.out.println("[ERROR] No records available.");
            return null;
        }
        Integer idx = readInt("Enter Record Index (0 to " + (database.size() - 1) + "): ");
        if (idx == null) return null;

        if (idx < 0 || idx >= database.size()) {
            System.out.println("[ERROR] Invalid index.");
            return null;
        }
        return database.get(idx);
    }

    private static Integer readInt(String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Please enter a valid whole number.");
            return null;
        }
    }

    private static Double readDouble(String prompt) {
        System.out.print(prompt);
        try {
            return Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Please enter a valid number.");
            return null;
        }
    }
}