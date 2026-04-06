package boundary_;

import entity.InterviewSchedule;
import adt.DoublyLinkedList;
import adt.DoublyLinkedInterface;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class InterviewScheduleUI {
    private Scanner scanner;

    public InterviewScheduleUI() {
        scanner = new Scanner(System.in);
    }

    public void displayMenu() {
        System.out.println("\n=== Interview Schedule Management ===");
        System.out.println("1. Schedule Interview");
        System.out.println("2. Update Interview");
        System.out.println("3. Reschedule Interview");
        System.out.println("4. View All Interviews");
        System.out.println("5. View Interview Sub-Menu");
        System.out.println("6. View Top Candidates by Job");
        System.out.println("7. Delete Interview");
        System.out.println("0. Return to Main Menu");
        System.out.print("Enter your choice: ");
    }

    public void displayViewInterviewSubMenu() {
        System.out.println("\n=== View Interview Sub-Menu ===");
        System.out.println("1. Filter Interviews");
        System.out.println("2. View Interviews by Status");
        System.out.println("3. View Interviews by Job");
        System.out.println("4. View Interviews by Candidate");
        System.out.println("5. View Interviews Ranking");
        System.out.println("0. Return to Main Menu");
        System.out.print("Enter your choice: ");
    }

    public int getMenuChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public InterviewSchedule inputInterviewDetails() {
        try {
            System.out.println("\n=== Schedule New Interview ===");
            int applicantId = 0;
            int jobId = 0;
            
            // Get and validate applicant ID
            while (true) {
                try {
                    applicantId = Integer.parseInt(getCandidateId());
                    if (applicantId < 2000) {
                        System.out.println("Invalid Applicant ID! Applicant IDs start from 2000.");
                        continue;
                    }
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a valid Applicant ID.");
                }
            }
            
            // Get and validate job ID
            while (true) {
                try {
                    jobId = Integer.parseInt(getJobId());
                    if (jobId < 1000) {
                        System.out.println("Invalid Job ID! Job IDs start from 1000.");
                        continue;
                    }
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a valid Job ID.");
                }
            }
            
            LocalDateTime dateTime = getDateTime();
            String location = getLocation();
            double matchScore = getScore();
            
            return new InterviewSchedule(0, applicantId, jobId, dateTime, location, 
                                       "PENDING", matchScore, "", 0, "");
        } catch (Exception e) {
            System.out.println("Error: Invalid input. " + e.getMessage());
            return null;
        }
    }

    public InterviewSchedule inputInterviewStatusDetails(int interviewId) {
        try {
            System.out.println("\n=== Update Interview Status ===");
            if (interviewId <= 0) {
                System.out.println("Invalid interview ID.");
                return null;
            }
            
            // Get and validate status
            String status = "";
            while (true) {
                System.out.print("Enter Status (PENDING/COMPLETED/CANCELLED/SUCCESSFUL/UNSUCCESSFUL): ");
                status = scanner.nextLine().trim().toUpperCase();
                if (status.equals("PENDING") || status.equals("COMPLETED") || 
                    status.equals("CANCELLED") || status.equals("SUCCESSFUL") || 
                    status.equals("UNSUCCESSFUL")) {
                    break;
                }
                System.out.println("Invalid status. Please enter one of: PENDING, COMPLETED, CANCELLED, SUCCESSFUL, UNSUCCESSFUL");
            }
            
            System.out.print("Enter Comments: ");
            String notes = scanner.nextLine();
            
            // Get and validate performance score
            double performanceScore = 0;
            while (true) {
                try {
                    System.out.print("Enter Score (0-100): ");
                    performanceScore = Double.parseDouble(scanner.nextLine());
                    if (performanceScore >= 0 && performanceScore <= 100) {
                        break;
                    }
                    System.out.println("Score must be between 0 and 100.");
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a number between 0 and 100.");
                }
            }
            
            System.out.print("Enter Feedback: ");
            String feedback = scanner.nextLine();
            
            // Create a new interview with only the fields we want to update
            return new InterviewSchedule(
                interviewId,  // actual interview ID
                0,  // not updating applicantId
                0,  // not updating jobId
                null,  // not updating dateTime
                "",  // not updating location
                status,  // new status
                0,  // not updating matchScore
                notes,  // new notes
                (int)performanceScore,  // new performance score
                feedback  // new feedback
            );
        } catch (Exception e) {
            System.out.println("Error: Invalid input. " + e.getMessage());
            return null;
        }
    }

    public int inputInterviewId() {
        try {
            return Integer.parseInt(getInterviewId());
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid interview ID format.");
            return -1;
        }
    }

    public String inputNewDateTime() {
        System.out.print("Enter new date and time (yyyy-MM-dd HH:mm): ");
        return scanner.nextLine();
    }

    public void listAllInterviews(String interviews) {
        System.out.println("\n=== All Interviews ===");
        System.out.println("=".repeat(120));
        System.out.printf("%-8s %-12s %-12s %-20s %-15s %-15s %-12s %-12s %-12s\n",
                        "ID", "Job ID", "Candidate", "Date & Time", "Location", "Status", "Match Score", "Performance", "Feedback");
        System.out.println("=".repeat(120));
        
        String[] lines = interviews.split("\n");
        for (String line : lines) {
            if (!line.trim().isEmpty()) {
                String[] parts = line.split(",", -1); // Use -1 to keep empty fields
                if (parts.length >= 9) {
                    // Ensure all parts have values, even if empty
                    for (int i = 0; i < parts.length; i++) {
                        if (parts[i] == null || parts[i].isEmpty()) {
                            parts[i] = "N/A";
                        }
                    }
                    System.out.printf("%-8s %-12s %-12s %-20s %-15s %-15s %-12s %-12s %-12s\n",
                                    parts[0], parts[1], parts[2], parts[3], parts[4], parts[5], parts[6], parts[7], parts[8]);
                }
            }
        }
        System.out.println("=".repeat(120));
    }

    public void listFilteredInterviews(DoublyLinkedInterface<InterviewSchedule> interviews) {
        System.out.println("\n=== Interview List ===");
        System.out.println("=".repeat(120));
        System.out.printf("%-8s %-12s %-12s %-20s %-15s %-15s %-12s %-12s %-12s\n",
                        "ID", "Job ID", "Candidate", "Date & Time", "Location", "Status", "Match Score", "Performance", "Feedback");
        System.out.println("=".repeat(120));
        
        for (int i = 0; i < interviews.getNumberOfEntries(); i++) {
            InterviewSchedule interview = interviews.getEntry(i);
            System.out.printf("%-8d %-12d %-12d %-20s %-15s %-15s %-12.2f %-12d %-12s\n",
                            interview.getId(),
                            interview.getJobId(),
                            interview.getApplicantId(),
                            interview.getInterviewDateTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")),
                            interview.getLocation(),
                            interview.getStatus(),
                            interview.getMatchScore(),
                            interview.getPerformanceScore(),
                            interview.getFeedback());
        }
        System.out.println("=".repeat(120));
    }

    public String getInterviewId() {
        System.out.print("Enter Interview ID: ");
        return scanner.nextLine();
    }

    public String getCandidateId() {
        System.out.print("Enter Applicant ID (starts from 2000): ");
        return scanner.nextLine();
    }

    public String getJobId() {
        System.out.print("Enter Job ID (starts from 1000): ");
        return scanner.nextLine();
    }

    public LocalDateTime getDateTime() {
        System.out.print("Enter Date (YYYY-MM-DD): ");
        String dateStr = scanner.nextLine();
        System.out.print("Enter Time (HH:mm): ");
        String timeStr = scanner.nextLine();
        return LocalDateTime.parse(dateStr + "T" + timeStr);
    }

    public String getLocation() {
        System.out.print("Enter Location: ");
        return scanner.nextLine();
    }

    public String getStatus() {
        System.out.print("Enter Status (PENDING/COMPLETED/CANCELLED/SUCCESSFUL/UNSUCCESSFUL): ");
        return scanner.nextLine().toUpperCase();
    }

    public double getScore() {
        System.out.print("Enter Score (0-100): ");
        return Double.parseDouble(scanner.nextLine());
    }

    public String getFeedback() {
        System.out.print("Enter Feedback: ");
        return scanner.nextLine();
    }

    public String getComments() {
        System.out.print("Enter Comments: ");
        return scanner.nextLine();
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }

    public void displayError(String error) {
        System.err.println("Error: " + error);
    }

    public int inputApplicantId() {
        try {
            return Integer.parseInt(getCandidateId());
        } catch (NumberFormatException e) {
            return 0;  // Return 0 for no filter
        }
    }

    public int inputJobId() {
        try {
            return Integer.parseInt(getJobId());
        } catch (NumberFormatException e) {
            return 0;  // Return 0 for no filter
        }
    }

    public String inputStatus() {
        try {
            return getStatus();
        } catch (Exception e) {
            return "";  // Return empty string for no filter
        }
    }

    public void viewInterviewReport() {
        System.out.println("\n=== Interview Schedule Report ===");
        System.out.println("----------------------------------------");
        System.out.println("Please check the management console for the full report.");
    }

    public void displayInterviewsByCandidate(DoublyLinkedInterface<InterviewSchedule> interviews, int candidateId) {
        if (interviews.getNumberOfEntries() == 0) {
            System.out.println("No interviews found for Candidate ID: " + candidateId);
            return;
        }

        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");

        System.out.println("\nInterviews for Candidate ID: " + candidateId);
        System.out.println("=======================================================================================");
        System.out.printf("%-10s %-10s %-15s %-10s %-10s %-10s %-20s\n", 
            "ID", "Job ID", "Date", "Time", "Status", "Score", "Location");
        System.out.println("=======================================================================================");
        
        for (int i = 0; i < interviews.getNumberOfEntries(); i++) {
            InterviewSchedule interview = interviews.getEntry(i);
            String dateStr = interview.getInterviewDateTime() != null ? 
                interview.getInterviewDateTime().format(dateFormatter) : "N/A";
            String timeStr = interview.getInterviewDateTime() != null ? 
                interview.getInterviewDateTime().format(timeFormatter) : "N/A";
            
            System.out.printf("%-10d %-10d %-15s %-10s %-10s %-10.2f %-20s\n",
                interview.getId(),
                interview.getJobId(),
                dateStr,
                timeStr,
                interview.getStatus(),
                interview.getMatchScore(),
                interview.getLocation());
        }
        System.out.println("=======================================================================================");
    }

    public void displayTopMatches(DoublyLinkedInterface<InterviewSchedule> matches, int limit) {
        System.out.println("\n=== Top " + limit + " High Performance (Successful/Completed Only) ===");
        System.out.println("=".toString().repeat(74));
        System.out.printf("%-8s %-8s %-12s %-12s %-10s %-10s\n", 
                        "ID", "Job ID", "Candidate", "Status", "Score", "Time");
        System.out.println("=".toString().repeat(74));
        
        for (int i = 0; i < matches.getNumberOfEntries(); i++) {
            InterviewSchedule interview = matches.getEntry(i);
            System.out.printf("%-8d %-8d %-12d %-12s %-10d %-10s\n",
                            interview.getId(),
                            interview.getJobId(),
                            interview.getApplicantId(),
                            interview.getStatus(),
                            interview.getPerformanceScore(),
                            interview.getInterviewDateTime().format(DateTimeFormatter.ofPattern("HH:mm")));
        }
        System.out.println("=".toString().repeat(74));
    }

    public void displayTopCandidatesByJob(DoublyLinkedInterface<InterviewSchedule> candidates) {
        if (candidates.getNumberOfEntries() == 0) {
            System.out.println("No valid completed interviews found.");
            return;
        }

        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");

        System.out.println("\n=== Top Candidates By Job ===");
        System.out.println("----------------------------------------");
        System.out.printf("%-10s %-15s %-10s %-15s %-10s %-15s\n", 
            "Job ID", "Candidate ID", "Status", "Match Score", "Performance", "Time");
        System.out.println("----------------------------------------");
        
        int currentJobId = -1;
        for (int i = 0; i < candidates.getNumberOfEntries(); i++) {
            InterviewSchedule interview = candidates.getEntry(i);
            String timeStr = interview.getInterviewDateTime() != null ? 
                interview.getInterviewDateTime().format(timeFormatter) : "N/A";
            
            if (currentJobId != interview.getJobId()) {
                if (currentJobId != -1) {
                    System.out.println("----------------------------------------");
                }
                currentJobId = interview.getJobId();
                System.out.println("\nTop Candidates for Job ID: " + currentJobId);
                System.out.println("----------------------------------------");
            }
            System.out.printf("%-10d %-15d %-10s %-15.2f %-10d %-15s\n",
                interview.getJobId(),
                interview.getApplicantId(),
                interview.getStatus(),
                interview.getMatchScore(),
                interview.getPerformanceScore(),
                timeStr);
        }
        System.out.println("----------------------------------------");
    }

    public void displayTopPerformingCandidates(DoublyLinkedInterface<InterviewSchedule> interviews) {
        if (interviews.getNumberOfEntries() == 0) {
            System.out.println("No interviews found.");
            return;
        }

        // Create a new list to store only successful and completed interviews
        DoublyLinkedInterface<InterviewSchedule> filteredInterviews = new DoublyLinkedList<>();
        
        // Filter interviews by status and add to new list
        for (int i = 0; i < interviews.getNumberOfEntries(); i++) {
            InterviewSchedule interview = interviews.getEntry(i);
            if (interview.getStatus().equals("SUCCESSFUL") || interview.getStatus().equals("COMPLETED")) {
                filteredInterviews.add(interview);
            }
        }

        if (filteredInterviews.getNumberOfEntries() == 0) {
            System.out.println("No successful or completed interviews found.");
            return;
        }

        // Create a new sorted list
        DoublyLinkedInterface<InterviewSchedule> sortedInterviews = new DoublyLinkedList<>();
        
        // For each position in filtered list
        while (filteredInterviews.getNumberOfEntries() > 0) {
            int highestScoreIndex = 0;
            double highestScore = filteredInterviews.getEntry(0).getMatchScore();
            
            // Find highest score in remaining interviews
            for (int i = 1; i < filteredInterviews.getNumberOfEntries(); i++) {
                double currentScore = filteredInterviews.getEntry(i).getMatchScore();
                if (currentScore > highestScore) {
                    highestScore = currentScore;
                    highestScoreIndex = i;
                }
            }
            
            // Add highest score interview to sorted list and remove from filtered list
            sortedInterviews.add(filteredInterviews.getEntry(highestScoreIndex));
            filteredInterviews.remove(highestScoreIndex + 1);  // +1 because remove is 1-based
        }

        System.out.println("\n=== Top Performing Candidates (Successful/Completed) ===");
        System.out.println("=======================================================================================");
        System.out.printf("%-10s %-10s %-15s %-10s %-10s %-10s %-20s\n", 
            "ID", "Job ID", "Date", "Time", "Status", "Score", "Location");
        System.out.println("=======================================================================================");
        
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
        
        // Display sorted interviews
        for (int i = 0; i < sortedInterviews.getNumberOfEntries(); i++) {
            InterviewSchedule interview = sortedInterviews.getEntry(i);
            String dateStr = interview.getInterviewDateTime() != null ? 
                interview.getInterviewDateTime().format(dateFormatter) : "N/A";
            String timeStr = interview.getInterviewDateTime() != null ? 
                interview.getInterviewDateTime().format(timeFormatter) : "N/A";
            
            System.out.printf("%-10d %-10d %-15s %-10s %-10s %-10.2f %-20s\n",
                interview.getId(),
                interview.getJobId(),
                dateStr,
                timeStr,
                interview.getStatus(),
                interview.getMatchScore(),
                interview.getLocation());
        }
        System.out.println("=======================================================================================");
    }
} 