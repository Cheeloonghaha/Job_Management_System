/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package boundary_;

import adt.DoublyLinkedList;
import entity.Job;
import entity.Skills;
import dao.SkillsManager;
import java.util.Scanner;
import adt.DoublyLinkedInterface;

/**
 *
 * @author HP
 */

public class JobManagementUI {

    private Scanner scanner = new Scanner(System.in);

    public int getMenuChoice() {
        System.out.println("\n---------------------------------------\n"
                + "JOB MANAGEMENT MENU: \n"
                + "---------------------------------------");
        System.out.println("1. Add new job");
        System.out.println("2. Remove jobs");
        System.out.println("3. Update a job");
        System.out.println("4. Filter jobs");
        System.out.println("5. Display all jobs");
        System.out.println("6. Generate Job Report");
        System.out.println("0. Quit\n");
        System.out.print("Enter choice: ");

        try {
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            System.out.println();
            return choice;
        } catch (java.util.InputMismatchException e) {
            scanner.nextLine(); // clear the invalid input
            System.out.println("\nInvalid input. Please enter a number.");
            System.out.print("Click one click to continue...");
            scanner.nextLine();
            return -1;
        }
    }

    // List UI - list all jobs
    public void listAllJobs(String outputStr) {
        System.out.println("\n********************\n"
                + "List of Applicants:\n"
                + "********************\n" + outputStr);
    }

    // List UI - list all filtered jobs
    public void listFilteredJobs(DoublyLinkedInterface<Job> outputStr) {
        System.out.println("\n********************\n"
                + "List of Applicants:\n"
                + "********************");
        if (outputStr == null || outputStr.getNumberOfEntries() == 0) {
            System.out.println("No jobs found.");
        } else {
            for (int i = 0; i < outputStr.getNumberOfEntries(); i++) {
                System.out.println(outputStr.getEntry(i));
            }
        }
        System.out.println();
    }

    public void displayJobReport(Object[] data) {
        int totalJobs = (int) data[0];
        DoublyLinkedInterface<String> uniqueLocations = (DoublyLinkedInterface<String>) data[1];
        DoublyLinkedInterface<Integer> locationCounts = (DoublyLinkedInterface<Integer>) data[2];
        DoublyLinkedInterface<String> uniqueJobTypes = (DoublyLinkedInterface<String>) data[3];
        DoublyLinkedInterface<Integer> jobTypeCounts = (DoublyLinkedInterface<Integer>) data[4];
        DoublyLinkedInterface<String> jobTitles = (DoublyLinkedInterface<String>) data[5];

        StringBuilder report = new StringBuilder();
        report.append("=========================================================================\n");
        report.append("------------------------------- JOB REPORT ------------------------------\n");
        report.append("=========================================================================\n");

        // print total jobs
        report.append(String.format("\nTotal Jobs: %d\n", totalJobs));
        
        // print list of all job titles
        report.append("\nList of All Job Titles:\n");
        report.append("+----------------------------+----------------------------+\n");
        report.append("| Job Title                  | Job Title                  |\n");
        report.append("+----------------------------+----------------------------+\n");
        // Display job titles in two columns
        for (int i = 0; i < jobTitles.getNumberOfEntries(); i += 2) {
            String title1 = jobTitles.getEntry(i);
            String title2 = (i + 1 < jobTitles.getNumberOfEntries()) ? jobTitles.getEntry(i + 1) : "";
            report.append(String.format("| %-26s | %-26s |\n", title1, title2));
        }
        report.append("+----------------------------+----------------------------+\n");

        // print number of jobs by location
        report.append("\nJobs by Location:\n");
        report.append("+----------------------------+------+----------------------------+------+\n");
        report.append("| Location                   | Count| Location                   | Count|\n");
        report.append("+----------------------------+------+----------------------------+------+\n");
        // Display locations in two columns
        for (int i = 0; i < uniqueLocations.getNumberOfEntries(); i += 2) {
            String loc1 = uniqueLocations.getEntry(i);
            Integer count1 = locationCounts.getEntry(i);
            String loc2 = (i + 1 < uniqueLocations.getNumberOfEntries()) ? uniqueLocations.getEntry(i + 1) : "";
            Integer count2 = (i + 1 < locationCounts.getNumberOfEntries()) ? locationCounts.getEntry(i + 1) : 0;
            report.append(String.format("| %-26s | %4d | %-26s | %4d |\n", loc1, count1, loc2, count2));
        }
        report.append("+----------------------------+------+----------------------------+------+\n");

        // print number of jobs by job type
        report.append("\nJobs by Job Type:\n");
        report.append("+----------------------------+------+\n");
        report.append("| Job Type                   | Count|\n");
        report.append("+----------------------------+------+\n");
        for (int i = 0; i < uniqueJobTypes.getNumberOfEntries(); i++) {
            report.append(String.format("| %-26s | %4d |\n", uniqueJobTypes.getEntry(i), jobTypeCounts.getEntry(i)));
        }
        report.append("+----------------------------+------+\n");
        
        report.append("\n=========================================================================\n");
        
        System.out.println(report);
    }

    public int inputJobId() {
        System.out.print("Enter job ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // consume newline
        return id;
    }

    public String inputJobTitle() {
        String title = "";
        while (title.trim().isEmpty()) {
            System.out.print("Enter job title: ");
            title = scanner.nextLine();
            if (title.trim().isEmpty()) {
                System.out.println("Job title cannot be empty. Please try again.");
            }
        }
        return title;
    }

    public String inputCompany() {
        System.out.print("Enter company name: ");
        return scanner.nextLine();
    }

    public String inputLocation() {
        System.out.print("Enter job location: ");
        return scanner.nextLine();
    }

    public String inputJobType() {
        String jobType;
        do {
            System.out.print("Enter job type (Full-Time or Internship): ");
            jobType = scanner.nextLine().trim();

            if (!jobType.equals("Full-Time") && !jobType.equals("Internship")) {
                System.out.println("Invalid job type. Please enter either 'Full-Time' or 'Internship'.");
            }
        } while (!jobType.equals("Full-Time") && !jobType.equals("Internship"));

        return jobType;
    }

    public double inputMinSalary() {
        System.out.print("Enter minimum salary: ");
        return scanner.nextDouble();
    }

    public double inputMaxSalary() {
        System.out.print("Enter maximum salary: ");
        double max = scanner.nextDouble();
        scanner.nextLine(); // consume newline
        return max;
    }

    public Job inputJobDetails() {

        System.out.println("\nEnter new job details:");
        String title = inputJobTitle();
        String company = inputCompany();
        String location = inputLocation();
        String jobType = inputJobType();
        double minSalary = inputMinSalary();
        double maxSalary = inputMaxSalary();
        int requiredExperience = inputRequiredExperience();
        DoublyLinkedList<Skills> requiredSkills = inputRequiredSkills();

        System.out.println();
        return new Job(title, company, location, jobType, minSalary, maxSalary, requiredExperience, requiredSkills);
    }

    public int inputRequiredExperience() {
        System.out.print("Enter required years experience: ");
        int years = scanner.nextInt();
        scanner.nextLine(); // consume newline
        return years;
    }

    public DoublyLinkedList<Skills> inputRequiredSkills() {
        DoublyLinkedList<Skills> requiredSkills = new DoublyLinkedList<>();
        SkillsManager skillsManager = SkillsManager.getInstance();
        String[] availableSkills = skillsManager.getSkillNames();

        // Display all available skills in a table format
        System.out.println("\nAvailable Skills:");
        System.out.println("+----+----------------------------+----+----------------------------+");
        System.out.println("| ID | Skill Name                 | ID | Skill Name                 |");
        System.out.println("+----+----------------------------+----+----------------------------+");
        for (int i = 0; i < availableSkills.length; i += 2) {
            System.out.printf("| %-2d | %-26s ", (i + 1), availableSkills[i]);
            if (i + 1 < availableSkills.length) {
                System.out.printf("| %-2d | %-26s |%n", (i + 2), availableSkills[i + 1]);
            } else {
                System.out.printf("| %-2d | %-26s |%n", (i + 2), "");
            }
        }
        System.out.println("+----+----------------------------+----+----------------------------+");

        System.out.print("\nEnter number of required skills (maximum 4): ");
        int skillCount = scanner.nextInt();
        while (skillCount > 4) {
            System.out.println("Error: Maximum 4 skills allowed.");
            System.out.print("Enter number of required skills (maximum 4): ");
            skillCount = scanner.nextInt();
        }
        scanner.nextLine(); // buffer

        // Table header for cumulative skills
        System.out.println("\nAll Required Skills:");
        System.out.println("+----------------------------+-------------+-----------+");
        System.out.println("| Skill Name                | Proficiency | Importance |");
        System.out.println("+----------------------------+-------------+-----------+");

        for (int i = 0; i < skillCount; i++) {
            System.out.print("Enter skill number (1-" + availableSkills.length + "): ");
            int skillIndex = scanner.nextInt() - 1;
            scanner.nextLine(); // buffer

            if (skillIndex >= 0 && skillIndex < availableSkills.length) {
                Skills selectedSkill = skillsManager.getSkill(availableSkills[skillIndex]);
                if (selectedSkill != null) {
                    System.out.print("Enter required proficiency (1-5): ");
                    int proficiency = scanner.nextInt();
                    while (proficiency < 1 || proficiency > 5) {
                        System.out.println("Invalid proficiency level. Please enter a value between 1 and 5.");
                        System.out.print("Enter required proficiency (1-5): ");
                        proficiency = scanner.nextInt();
                    }
                    System.out.print("Enter importance (1-3): ");
                    int importance = scanner.nextInt();
                    while (importance < 1 || importance > 3) {
                        System.out.println("Invalid importance level. Please enter a value between 1 and 3.");
                        System.out.print("Enter importance (1-3): ");
                        importance = scanner.nextInt();
                    }
                    scanner.nextLine(); // buffer

                    requiredSkills.add(new Skills(selectedSkill.getName(), proficiency, importance));

                    // Display all skills added so far
                    System.out.println("\nAll Skills:");
                    System.out.println("+----------------------------+-------------+-----------+");
                    System.out.println("| Skill Name                | Proficiency | Importance |");
                    System.out.println("+----------------------------+-------------+-----------+");
                    for (int j = 0; j < requiredSkills.getNumberOfEntries(); j++) {
                        Skills skill = requiredSkills.getEntry(j);
                        System.out.printf("| %-26s | %-11d | %-9d |%n",
                                skill.getName(), skill.getProficiency(), skill.getImportance());
                    }
                    System.out.println("+----------------------------+-------------+-----------+");
                }
            } else {
                System.out.println("Invalid skill number. Please try again.");
                i--; // retry this skill
            }
        }
        return requiredSkills;
    }
}
