/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;


import java.util.Scanner;

import adt.DoublyLinkedList;
import boundary_.MatchEngineUI;
import entity.Applicant;
import entity.Job;
import entity.Skills;


/**
 *
 * @author HP
 */

public class MatchEngine {
    private Scanner sc = new Scanner(System.in);
    private DoublyLinkedList<Applicant> applicantList;
    private DoublyLinkedList<Job> jobList;

    public MatchEngine() {
        JobManagement jobManagement = new JobManagement();
        ApplicantManagement applicantManagement = new ApplicantManagement();
        
        this.applicantList = (DoublyLinkedList<Applicant>) applicantManagement.getApplicantList();
        this.jobList = (DoublyLinkedList<Job>) jobManagement.getJobList();
    }

    

    public DoublyLinkedList<Job> matchJobsForApplicant(Applicant applicant) {
        DoublyLinkedList<Job> matchedJobs = new DoublyLinkedList<>();
        for (int i = 0; i < jobList.getNumberOfEntries(); i++) {
            Job job = jobList.getEntry(i);
            if (isMatch(applicant, job)) {
                matchedJobs.add(job);
            }
        }
        return matchedJobs;
    }

    public DoublyLinkedList<Applicant> matchApplicantsForJob(Job job) {
        DoublyLinkedList<Applicant> matchedApplicants = new DoublyLinkedList<>();
        for (int i = 0; i < applicantList.getNumberOfEntries(); i++) {
            Applicant applicant = applicantList.getEntry(i);
            if (isMatch(applicant, job)) {
                matchedApplicants.add(applicant);
            }
        }
        return matchedApplicants;
    }

    private static class MatchScore {
        double locationScore;
        double experienceScore;
        double skillsScore;
        double jobTypeScore;
        double totalScore;
        
        @Override
        public String toString() {
            return String.format(
                "Match Score Breakdown:\n" +
                "Location: %.2f%%\n" +
                "Experience: %.2f%%\n" +
                "Job Type: %.2f%%\n" +
                "Skills: %.2f%%\n" +
                "Total Score: %.2f%%",
                locationScore * 100,
                experienceScore * 100,
                jobTypeScore * 100,
                skillsScore * 100,
                totalScore * 100
            );
        }
    }

    //All scores must >0 (all the attributes must be matched): LOCATION, EXPERIENCE, SKILLS, JOB TYPE 
    private boolean isMatch(Applicant applicant, Job job) {
        MatchScore matchScore = calculateMatchScore(applicant, job);
        // Consider a match if location and experience match with at least one skill
        return (matchScore.locationScore > 0 && matchScore.experienceScore > 0 && matchScore.skillsScore > 0 && matchScore.jobTypeScore > 0);
    }

    private MatchScore calculateMatchScore(Applicant applicant, Job job) {
        MatchScore score = new MatchScore();
        
        // Location match (15% weight)
        score.locationScore = applicant.getLocation().equalsIgnoreCase(job.getLocation()) ? 1.0 : 0.0;
        
        // Experience match (25% weight)
        if (applicant.getYearsExperience() >= job.getRequiredExperience()) {
            score.experienceScore = 1.0;
        } else {
            score.experienceScore = 0; 
        }
        
        // Job type match (20% weight)
        score.jobTypeScore = applicant.getDesiredJobType().equalsIgnoreCase(job.getJobType()) ? 1.0 : 0.0;

        // Skills match (50% weight) - Modified to match 1-2 skills
        double skillScore = 0.0;
        int matchedSkills = 0;
        DoublyLinkedList<Skills> requiredSkills = job.getRequiredSkills();
        int totalSkills = requiredSkills.getNumberOfEntries();
        
        // Find the best 1-2 skill matches
        for (int i = 0; i < totalSkills && matchedSkills < 2; i++) {
            Skills required = requiredSkills.getEntry(i);
            Skills applicantSkill = applicant.getSkillByName(required.getName());
            
            if (applicantSkill != null) {
                double similarityScore = applicantSkill.calculateSimilarity(required);
                double proficiencyMatch = applicantSkill.getProficiency() >= required.getProficiency() ? 1.0 :
                                         applicantSkill.getProficiency() >= required.getProficiency() * 0.8 ? 0.8 : 0.5;
                
                skillScore += (similarityScore * proficiencyMatch);
                matchedSkills++;
            } else {
                // Look for similar skills in the same category
                for (int j = 0; j < applicant.getSkills().getNumberOfEntries(); j++) {
                    Skills candidateSkill = applicant.getSkills().getEntry(j);
                    if (candidateSkill.getCategory().equals(required.getCategory())) {
                        skillScore += 0.5; // 50% score for category match
                        matchedSkills++;
                        break;
                    }
                }
            }
        }


        
        // Calculate final skill score based on matched skills
        score.skillsScore = matchedSkills > 0 ? skillScore / Math.min(2, totalSkills) : 0;

        // Calculate weighted total score
        score.totalScore = (score.locationScore * 0.15) +
                          (score.experienceScore * 0.25) +
                          (score.jobTypeScore * 0.20) +
                          (score.skillsScore * 0.40);

        return score;
    }

    // === Getters for UI ===
    public DoublyLinkedList<Applicant> getApplicantList() {
        return applicantList;
    }

    public DoublyLinkedList<Job> getJobList() {
        return jobList;
    }
    
    public String getMatchScore(Applicant applicant, Job job) {
        return calculateMatchScore(applicant, job).toString();
    }

    //-----------------------------------------------------------------------------

    public void runMatchEngine(){
        int choice;
        do {
            try {
                System.out.println("\n=== MATCHING ENGINE MENU ===");
                System.out.println("1. Match Applicants to a Job");
                System.out.println("2. Match Jobs to an Applicant");
                System.out.println("0. Back to Main Menu");
                System.out.print("Enter choice: ");
                if (sc.hasNextInt()) {
                    choice = sc.nextInt();
                    sc.nextLine(); // consume newline

                    switch (choice) {
                        case 1 ->
                            new MatchEngineUI(this).displayMatchApplicantsForJob();
                        case 2 ->
                            new MatchEngineUI(this).displayMatchJobsForApplicant();
                        case 0 ->
                            System.out.println("Returning to main menu...");
                        default ->
                            System.out.println("Invalid choice. Please enter 0, 1, or 2.");
                    }
                } else {
                    System.out.println("\nInvalid input. Please enter a number.\n\n");
                    sc.next(); // clear invalid input
                    choice = -1;
                }
            } catch (Exception e) {
                System.out.println("An error occurred: " + e.getMessage());
                choice = -1;
            }
        } while (choice != 0);
    }

    public static void main(String[] args) {
        MatchEngine matchEngine = new MatchEngine();
        matchEngine.runMatchEngine();
    }

}
