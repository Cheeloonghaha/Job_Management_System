/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import utility_.ErrorMessageUI;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author HP
 */

public class InternshipAPP {
    private static Scanner scanner = new Scanner(System.in);
    private static MatchEngine matchEngine = new MatchEngine();
    private static ApplicantManagement applicantMgmt = new ApplicantManagement();
    private static JobManagement jobMgmt = new JobManagement();
    private static InterviewScheduleManagement interviewMgmt = new InterviewScheduleManagement();

    public static void main(String[] args) {
        int choice;
        do {
            displayMainMenu();
            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // consume newline
            } catch (InputMismatchException e) {
                System.out.println("\nInvalid input. Please enter a valid integer.");
                System.out.print("Click one click to continew...");
                scanner.nextLine(); // consume the invalid input
                choice = -1; // set choice to an invalid value to continue the loop
            }

            switch (choice) {
                case 1:
                    applicantMgmt.runApplicantManagement();
                    break;
                case 2:
                    jobMgmt.runJobManagement();
                    break;
                case 3:
                    interviewMgmt.runInterviewScheduleManagement();
                    break;
                case 4:
                    matchEngine.runMatchEngine();
                    break;
                case 0:
                    ErrorMessageUI.displayExitMessage();
                    break;
                default:
                    ErrorMessageUI.displayInvalidChoiceMessage();
            }
        } while (choice != 0);
    }

    private static void displayMainMenu() {
        System.out.println("\n=================================");
        System.out.println("INTERNSHIP MANAGEMENT SYSTEM");
        System.out.println("=================================");
        System.out.println("1. Applicant Management");
        System.out.println("2. Job Management");
        System.out.println("3. Interview Schedule");
        System.out.println("4. Match Engine");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }
}
