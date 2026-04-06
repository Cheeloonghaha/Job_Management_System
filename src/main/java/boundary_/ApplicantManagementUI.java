/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package boundary_;

import adt.DoublyLinkedList;
import entity.Applicant;
import entity.Skills;
import dao.SkillsManager;
import java.util.Scanner;
import adt.DoublyLinkedInterface;

/**
 *
 * @author HP
 */

public class ApplicantManagementUI {

    private Scanner sc = new Scanner(System.in);

    public int getMenuChoice() {
        System.out.println("\n---------------------------------------\n"
                + "APPLICATION MANAGEMENT MENU: \n"
                + "---------------------------------------");

        System.out.println("1. Add Applicant");
        System.out.println("2. Remove Applicant");
        System.out.println("3. Update Applicant");
        System.out.println("4. Filter Applicants");
        System.out.println("5. Display All Applicants");
        System.out.println("6. Generate Applicant Report");
        System.out.println("0. Quit");
        System.out.print("Enter your choice: ");

        try {
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline
            System.out.println();
            return choice;
        } catch (java.util.InputMismatchException e) {
            sc.nextLine(); // clear the invalid input
            System.out.println("\nInvalid input. Please enter a number.");
            System.out.print("Click one click to continue...");
            sc.nextLine();
            return -1;
        }
    }

    public Applicant inputApplicantDetails() {

        String name = inputName();
        String email = inputEmail();
        String qualifications = inputQualification();
        String location = inputLocation();
        String jobType = inputJobType();
        int yearsExperience = inputYearsExperience();
        DoublyLinkedList<Skills> skills = inputSkills();

        return new Applicant(name, email, qualifications, location, jobType, yearsExperience, skills);
    }

    public int inputApplicantId() {
        System.out.print("Enter Applicant ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline
        return id;
    }

    public String inputName() {
        System.out.print("Name: ");
        return sc.nextLine();
    }

    public String inputEmail() {
        System.out.print("Email: ");
        return sc.nextLine();
    }

    public String inputQualification() {
        System.out.print("Qualification: ");
        return sc.nextLine();
    }

    public String inputLocation() {
        System.out.print("Location: ");
        return sc.nextLine();
    }

    public String inputJobType() {
        String jobType;
        do {
            System.out.print("Enter job type (Full-Time or Internship): ");
            jobType = sc.nextLine().trim();

            if (!jobType.equals("Full-Time") && !jobType.equals("Internship")) {
                System.out.println("Invalid job type. Please enter either 'Full-Time' or 'Internship'.");
            }
        } while (!jobType.equals("Full-Time") && !jobType.equals("Internship"));

        return jobType;
    }

    public int inputYearsExperience() {
        System.out.print("Years of experience in your field: ");
        int years = sc.nextInt();
        sc.nextLine(); // consume newline
        return years;
    }

    public DoublyLinkedList<Skills> inputSkills() {
        DoublyLinkedList<Skills> skills = new DoublyLinkedList<>();
        SkillsManager skillsManager = SkillsManager.getInstance();
        String[] availableSkills = skillsManager.getSkillNames();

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

        System.out.print("\nEnter number of skills you have (maximum 4): ");
        int skillCount = sc.nextInt();
        while (skillCount > 4) {
            System.out.println("Error: Maximum 4 skills allowed.");
            System.out.print("Enter number of skills you have (maximum 4): ");
            skillCount = sc.nextInt();
        }
        sc.nextLine(); // buffer

        for (int i = 0; i < skillCount; i++) {
            System.out.print("Enter skill number (1-" + availableSkills.length + "): ");
            int skillIndex = sc.nextInt() - 1;
            sc.nextLine(); // buffer

            if (skillIndex >= 0 && skillIndex < availableSkills.length) {
                Skills selectedSkill = skillsManager.getSkill(availableSkills[skillIndex]);
                if (selectedSkill != null) {
                    System.out.print("Enter your proficiency level (1-5): ");
                    int proficiency = sc.nextInt();
                    while (proficiency < 1 || proficiency > 5) {
                        System.out.println("Invalid proficiency level. Please enter a value between 1 and 5.");
                        System.out.print("Enter your proficiency level (1-5): ");
                        proficiency = sc.nextInt();
                    }
                    sc.nextLine(); // buffer

                    // Use the same importance level as the predefined skill
                    skills.add(new Skills(selectedSkill.getName(), proficiency, selectedSkill.getImportance()));

                    // Display all added skills in table format
                    System.out.println("\nAdded Skills:");
                    System.out.println("+----------------------------+------------+");
                    System.out.println("| Skill Name                | Proficiency |");
                    System.out.println("+----------------------------+------------+");
                    // Display all skills added so far
                    for (int j = 0; j < skills.getNumberOfEntries(); j++) {
                        Skills skill = skills.getEntry(j);
                        System.out.printf("| %-26s | %-11d |%n", skill.getName(), skill.getProficiency());
                    }
                    System.out.println("+----------------------------+------------+");
                }
            } else {
                System.out.println("Invalid skill number. Please try again.");
                i--; // retry this skill
            }
        }
        return skills;
    }

    public void listAllApplicants(String outputStr) {
        System.out.println("\n********************\n"
                + "List of Applicants:\n"
                + "********************\n" + outputStr);
    }

    public void displayApplicantReport(Object[] data) {
        int totalApplicants = (int) data[0];
        DoublyLinkedInterface<String> uniqueLocations = (DoublyLinkedInterface<String>) data[1];
        DoublyLinkedInterface<Integer> locationCounts = (DoublyLinkedInterface<Integer>) data[2];
        DoublyLinkedInterface<String> uniqueJobTypes = (DoublyLinkedInterface<String>) data[3];
        DoublyLinkedInterface<Integer> jobTypeCounts = (DoublyLinkedInterface<Integer>) data[4];
        DoublyLinkedInterface<String> applicantNames = (DoublyLinkedInterface<String>) data[5];

        System.out.println("=========================================================================");
        System.out.println("---------------------------- Applicant Report ---------------------------");
        System.out.println("=========================================================================\n");
        System.out.println("Total Applicants: " + totalApplicants);
        
        System.out.println("\nList of Applicants:");
        System.out.println("+----------------------------+----------------------------+");
        System.out.println("| Applicant Name             | Applicant Name             |");
        System.out.println("+----------------------------+----------------------------+");
        for (int i = 0; i < applicantNames.getNumberOfEntries(); i += 2) {
            String name1 = applicantNames.getEntry(i);
            String name2 = (i + 1 < applicantNames.getNumberOfEntries()) ? applicantNames.getEntry(i + 1) : "";
            System.out.printf("| %-26s | %-26s |%n", name1, name2);
        }
        System.out.println("+----------------------------+----------------------------+");

        System.out.println("\nApplicants by Location:");
        System.out.println("+----------------------------+------+----------------------------+------+");
        System.out.println("| Location                   | Count| Location                   | Count|");
        System.out.println("+----------------------------+------+----------------------------+------+");
        for (int i = 0; i < uniqueLocations.getNumberOfEntries(); i += 2) {
            String loc1 = uniqueLocations.getEntry(i);
            int count1 = locationCounts.getEntry(i);
            String loc2 = (i + 1 < uniqueLocations.getNumberOfEntries()) ? uniqueLocations.getEntry(i + 1) : "";
            int count2 = (i + 1 < locationCounts.getNumberOfEntries()) ? locationCounts.getEntry(i + 1) : 0;
            System.out.printf("| %-26s | %4d | %-26s | %4d |%n", loc1, count1, loc2, count2);
        }
        System.out.println("+----------------------------+------+----------------------------+------+");
        
        System.out.println("\nApplicants by Desired Job Type:");
        System.out.println("+----------------------------+------+");
        System.out.println("| Job Type                   | Count|");
        System.out.println("+----------------------------+------+");
        for (int i = 0; i < uniqueJobTypes.getNumberOfEntries(); i++) {
            System.out.printf("| %-26s | %4d |%n", uniqueJobTypes.getEntry(i), jobTypeCounts.getEntry(i));
        }
        System.out.println("+----------------------------+------+");

        System.out.println("\n=========================================================================");
        
        
    }

    public void listFilteredApplicants(DoublyLinkedInterface<Applicant> applicants) {
        System.out.println("\n********************\n"
                + "List of Applicants:\n"
                + "********************");
        if (applicants == null || applicants.getNumberOfEntries() == 0) {
            System.out.println("No applicants found.");
        } else {
            for (int i = 0; i < applicants.getNumberOfEntries(); i++) {
                System.out.println(applicants.getEntry(i));
            }
        }

    }
}
