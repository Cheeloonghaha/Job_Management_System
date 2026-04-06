/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package boundary_;

import adt.DoublyLinkedList;
import control.MatchEngine;
import entity.Applicant;
import entity.Job;
import java.util.Scanner;

/**
 *
 * @author HP
 */

public class MatchEngineUI {

    private MatchEngine matchEngine;
    private Scanner sc = new Scanner(System.in);

    public MatchEngineUI(MatchEngine matchEngine) {
        this.matchEngine = matchEngine;
    }

    

    public void displayMatchApplicantsForJob() {
        System.out.print("Enter Job ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        Job job = findJobById(id);
        if (job != null) {
            System.out.println("\nJob Details:");
            System.out.println(job);
            System.out.println("\n--- Matched Applicants ---");
            System.out.println("========================================================");
            DoublyLinkedList<Applicant> matchedApplicants = matchEngine.matchApplicantsForJob(job);
            if (matchedApplicants.isEmpty()) {
                System.out.println("No suitable applicants found.");
            } else {
                for (int i = 0; i < matchedApplicants.getNumberOfEntries(); i++) {
                    Applicant applicant = matchedApplicants.getEntry(i);
                    System.out.println(applicant);
                    System.out.println("Match Analysis:");
                    System.out.println(matchEngine.getMatchScore(applicant, job));
                    System.out.println("========================================================");
                }
            }
        } else {
            System.out.println("Job not found.");
        }
    }

    public void displayMatchJobsForApplicant() {
        System.out.print("Enter Applicant ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        Applicant applicant = findApplicantById(id);
        if (applicant != null) {
            System.out.println("\nApplicant Details:");
            System.out.println(applicant);
            System.out.println("\n--- Matched Jobs ---");
            System.out.println("========================================================");
            DoublyLinkedList<Job> matchedJobs = matchEngine.matchJobsForApplicant(applicant);
            if (matchedJobs.isEmpty()) {
                System.out.println("No suitable jobs found.");
            } else {
                for (int i = 0; i < matchedJobs.getNumberOfEntries(); i++) {
                    Job job = matchedJobs.getEntry(i);
                    System.out.println(job);
                    System.out.println("\nMatch Analysis:");
                    System.out.println(matchEngine.getMatchScore(applicant, job));
                    System.out.println("========================================================");
                }
            }
        } else {
            System.out.println("Applicant not found.");
        }
    }

    private Applicant findApplicantById(int id) {
        for (int i = 0; i < matchEngine.getApplicantList().getNumberOfEntries(); i++) {
            Applicant a = matchEngine.getApplicantList().getEntry(i);
            if (a.getId() == id) {
                return a;
            }
        }
        return null;
    }

    private Job findJobById(int id) {
        for (int i = 0; i < matchEngine.getJobList().getNumberOfEntries(); i++) {
            Job j = matchEngine.getJobList().getEntry(i);
            if (j.getId() == id) {
                return j;
            }
        }
        return null;
    }
}
