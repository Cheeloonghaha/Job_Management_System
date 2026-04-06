package control;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

import adt.DoublyLinkedInterface;
import adt.DoublyLinkedList;
import boundary_.InterviewScheduleUI;
import dao.ApplicantDao;
import dao.InterviewScheduleDAO;
import dao.JobDao;
import entity.Applicant;
import entity.InterviewSchedule;
import utility_.ErrorMessageUI;

public class InterviewScheduleManagement {
    private static final int MIN_JOB_ID = 1000;  // Matches Job module's starting ID
    private static final int MIN_APPLICANT_ID = 2000;  // Matches Applicant module's starting ID
    private DoublyLinkedInterface<InterviewSchedule> interviewList;
    private InterviewScheduleUI interviewUI;
    private InterviewScheduleDAO interviewDao;
    private JobDao jobDao;
    private ApplicantDao applicantDao;
    private Scanner scanner = new Scanner(System.in);

    public InterviewScheduleManagement() {
        interviewList = new DoublyLinkedList<>();
        interviewUI = new InterviewScheduleUI();
        interviewDao = new InterviewScheduleDAO();
        jobDao = new JobDao();
        applicantDao = new ApplicantDao();
        
        // Load data from file
        interviewList = interviewDao.retrieveFromFile();
        
        // If the list is empty, initialize with sample data
        if (interviewList.getNumberOfEntries() == 0) {
            interviewDao.resetData();
            interviewList = interviewDao.retrieveFromFile();
        }
    }

    private boolean isValidJobId(int jobId) {
        // Only check if job ID is within valid range
        return jobId >= MIN_JOB_ID;
    }

    private boolean isValidApplicantId(int applicantId) {
        // Check if applicant exists in the applicant list
        DoublyLinkedInterface<Applicant> applicants = applicantDao.retrieveFromFile();
        for (int i = 0; i < applicants.getNumberOfEntries(); i++) {
            if (applicants.getEntry(i).getId() == applicantId) {
                return true;
            }
        }
        return false;
    }

    private boolean isJobProcessed(DoublyLinkedInterface<Integer> processedJobs, int jobId) {
        for (int i = 0; i < processedJobs.getNumberOfEntries(); i++) {
            if (processedJobs.getEntry(i) == jobId) {
                return true;
            }
        }
        return false;
    }

    public DoublyLinkedInterface<InterviewSchedule> getInterviewsByStatus(String status) {
        DoublyLinkedInterface<InterviewSchedule> result = new DoublyLinkedList<>();
        for (int i = 0; i < interviewList.getNumberOfEntries(); i++) {
            InterviewSchedule schedule = interviewList.getEntry(i);
            if (schedule.getStatus().equalsIgnoreCase(status)) {
                result.add(schedule);
            }
        }
        return result;
    }

    public DoublyLinkedInterface<InterviewSchedule> getInterviewsByApplicant(int applicantId) {
        if (!isValidApplicantId(applicantId)) {
            System.out.println("\nInvalid Applicant ID! Please enter a valid applicant ID.");
            return new DoublyLinkedList<>();
        }

        DoublyLinkedInterface<InterviewSchedule> result = new DoublyLinkedList<>();
        for (int i = 0; i < interviewList.getNumberOfEntries(); i++) {
            InterviewSchedule schedule = interviewList.getEntry(i);
            if (schedule.getApplicantId() == applicantId) {
                result.add(schedule);
            }
        }
        return result;
    }

    public DoublyLinkedInterface<InterviewSchedule> getInterviewsByJob(int jobId) {
        if (!isValidJobId(jobId)) {
            System.out.println("\nInvalid Job ID! Please enter a valid job ID.");
            return new DoublyLinkedList<>();
        }

        DoublyLinkedInterface<InterviewSchedule> result = new DoublyLinkedList<>();
        
        // First sort the list to ensure binary search works correctly
        interviewList.sort();
        
        // Use binary search to find the first occurrence of the job ID
        for (int i = 0; i < interviewList.getNumberOfEntries(); i++) {
            InterviewSchedule interview = interviewList.getEntry(i);
            if (interview.getJobId() == jobId) {
                result.add(interview);
            }
        }
        
        return result;
    }

    public DoublyLinkedInterface<InterviewSchedule> getTopMatches(int limit) {
        if (limit <= 0) {
            System.out.println("Please enter a positive number.");
            return new DoublyLinkedList<>();
        }

        DoublyLinkedInterface<InterviewSchedule> result = new DoublyLinkedList<>();
        DoublyLinkedInterface<InterviewSchedule> sortedByScore = new DoublyLinkedList<>();
        
        // Copy valid interviews
        for (int i = 0; i < interviewList.getNumberOfEntries(); i++) {
            InterviewSchedule interview = interviewList.getEntry(i);
            // Only include completed and successful interviews
            if (interview.getStatus().equals("COMPLETED") || 
                interview.getStatus().equals("SUCCESSFUL")) {
                sortedByScore.add(interview);
            }
        }

        if (sortedByScore.getNumberOfEntries() == 0) {
            System.out.println("No valid interviews found to rank.");
            return result;
        }

        // Sort the list by performance score
        sortedByScore.sort();
        
        // Get top matches up to the limit
        int count = Math.min(limit, sortedByScore.getNumberOfEntries());
        for (int i = 0; i < count; i++) {
            result.add(sortedByScore.getEntry(i));
        }
        
        return result;
    }

    public DoublyLinkedInterface<InterviewSchedule> getSuccessfulCandidates() {
        // Create a new list for sorting
        DoublyLinkedInterface<InterviewSchedule> sortedList = new DoublyLinkedList<>();
        // Copy all SUCCESSFUL interviews
        for (int i = 0; i < interviewList.getNumberOfEntries(); i++) {
            InterviewSchedule schedule = interviewList.getEntry(i);
            if (schedule.getStatus().equals("SUCCESSFUL")) {
                sortedList.add(schedule);
            }
        }
        
        // Sort the list
        sortedList.sort();
        return sortedList;
    }

    public DoublyLinkedInterface<InterviewSchedule> getTopCandidatesByJob() {
        DoublyLinkedInterface<InterviewSchedule> result = new DoublyLinkedList<>();
        DoublyLinkedInterface<Integer> processedJobs = new DoublyLinkedList<>();
        
        // First sort the list to ensure proper ordering
        interviewList.sort();
        
        // For each interview
        for (int i = 0; i < interviewList.getNumberOfEntries(); i++) {
            InterviewSchedule interview = interviewList.getEntry(i);
            int jobId = interview.getJobId();
            
            // Skip if we've already processed this job
            if (isJobProcessed(processedJobs, jobId)) {
                continue;
            }
            
            // Find the best candidate for this job
            InterviewSchedule bestCandidate = null;
            int highestPerformance = -1;
            
            // Look through all interviews for this job
            for (int j = 0; j < interviewList.getNumberOfEntries(); j++) {
                InterviewSchedule current = interviewList.getEntry(j);
                if (current.getJobId() == jobId && 
                    (current.getStatus().equals("COMPLETED") || 
                     current.getStatus().equals("SUCCESSFUL")) &&
                    current.getPerformanceScore() > highestPerformance) {
                    bestCandidate = current;
                    highestPerformance = current.getPerformanceScore();
                }
            }
            
            if (bestCandidate != null) {
                result.add(bestCandidate);
                processedJobs.add(jobId);
            }
        }
        
        // Sort the result list by job ID
        result.sort();
        
        return result;
    }

    public void sortByDate() {
        // Create a new sorted list
        DoublyLinkedList<InterviewSchedule> sortedList = new DoublyLinkedList<>();
        // Copy all interviews
        for (int i = 0; i < interviewList.getNumberOfEntries(); i++) {
            sortedList.add(interviewList.getEntry(i));
        }
        
        // Sort the list using the comparator
        sortedList.sort((a, b) -> a.compareByDateTime(b));
        
        // Update the original list
        interviewList = sortedList;
        // Save the sorted list
        interviewDao.saveToFile(interviewList);
    }

    public boolean scheduleInterview(int applicantId, int jobId, LocalDateTime interviewDateTime, 
                                   String location, double matchScore) {
        if (!isValidJobId(jobId)) {
            System.out.println("\nInvalid Job ID! Please enter a valid job ID.");
            return false;
        }

        // Find the highest existing ID
        int maxId = 0;
        for (int i = 0; i < interviewList.getNumberOfEntries(); i++) {
            InterviewSchedule interview = interviewList.getEntry(i);
            if (interview.getId() > maxId) {
                maxId = interview.getId();
            }
        }

        // Create new interview with next ID in sequence
        InterviewSchedule newInterview = new InterviewSchedule(
            maxId + 1,  // next ID in sequence
            applicantId,
            jobId,
            interviewDateTime,
            location,
            "PENDING",
            matchScore,
            "",
            0,
            ""
        );

        boolean success = interviewList.add(newInterview);
        if (success) {
            interviewDao.saveToFile(interviewList);
            sortByDate(); // Sort after adding
            
            // Immediately update the interview status using the new interview's ID
            System.out.println("\nNow updating the interview status...");
            int newInterviewId = newInterview.getId();
            InterviewSchedule updatedInterview = interviewUI.inputInterviewStatusDetails(newInterviewId);
            if (updatedInterview != null) {
                // Create a new interview with all fields properly set
                InterviewSchedule finalInterview = new InterviewSchedule(
                    newInterview.getId(),
                    newInterview.getApplicantId(),
                    newInterview.getJobId(),
                    newInterview.getInterviewDateTime(),
                    newInterview.getLocation(),
                    updatedInterview.getStatus(),
                    newInterview.getMatchScore(),
                    updatedInterview.getNotes(),
                    updatedInterview.getPerformanceScore(),
                    updatedInterview.getFeedback()
                );

                boolean updateSuccess = interviewList.update(finalInterview);
                if (updateSuccess) {
                    interviewDao.saveToFile(interviewList);
                    sortByDate(); // Sort after updating
                    System.out.println("Interview status updated successfully!");
                } else {
                    System.out.println("Failed to update interview status.");
                }
            } else {
                System.out.println("Invalid status update details provided.");
            }
        }
        return success;
    }

    public void updateInterviewStatus() {
        int interviewId = interviewUI.inputInterviewId();
        InterviewSchedule existingInterview = findInterviewById(interviewId);

        if (existingInterview != null) {
            InterviewSchedule updatedInterview = interviewUI.inputInterviewStatusDetails(interviewId);
            if (updatedInterview != null) {
                // Create a new interview with all fields properly set
                InterviewSchedule newInterview = new InterviewSchedule(
                    existingInterview.getId(),
                    existingInterview.getApplicantId(),
                    existingInterview.getJobId(),
                    existingInterview.getInterviewDateTime(),
                    existingInterview.getLocation(),
                    updatedInterview.getStatus().toUpperCase(), // Ensure status is uppercase
                    existingInterview.getMatchScore(),
                    updatedInterview.getNotes(),
                    updatedInterview.getPerformanceScore(),
                    updatedInterview.getFeedback()
                );

                // Update the interview using the update method
                boolean success = interviewList.update(newInterview);
                if (success) {
                    // Save changes to file
                    interviewDao.saveToFile(interviewList);
                    sortByDate(); // Sort after updating
                    System.out.println("Interview status updated successfully!");
                } else {
                    System.out.println("Failed to update interview status.");
                }
            } else {
                System.out.println("Invalid status update details provided.");
            }
        } else {
            System.out.println("\nInterview not found with ID: " + interviewId);
        }
    }

    public void scheduleNewInterview() {
        InterviewSchedule newInterview = interviewUI.inputInterviewDetails();
        if (newInterview != null) {
            boolean success = scheduleInterview(
                newInterview.getApplicantId(),
                newInterview.getJobId(),
                newInterview.getInterviewDateTime(),
                newInterview.getLocation(),
                newInterview.getMatchScore()
            );
            if (success) {
                System.out.println("Interview scheduled successfully!");
            } else {
                System.out.println("Failed to schedule interview.");
            }
        } else {
            System.out.println("Invalid interview details provided.");
        }
    }

    public void rescheduleInterview() {
        int interviewId = interviewUI.inputInterviewId();
        InterviewSchedule existingInterview = findInterviewById(interviewId);

        if (existingInterview != null) {
            String newDateTime = interviewUI.inputNewDateTime();
            if (validateDateTime(newDateTime)) {
                try {
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
                    LocalDateTime newDateTimeObj = LocalDateTime.parse(newDateTime, formatter);
                    
                    // Create a new interview with updated date/time
                    InterviewSchedule updatedInterview = new InterviewSchedule(
                        existingInterview.getId(),
                        existingInterview.getApplicantId(),
                        existingInterview.getJobId(),
                        newDateTimeObj,
                        existingInterview.getLocation(),
                        "RESCHEDULED",
                        existingInterview.getMatchScore(),
                        "Interview rescheduled to " + newDateTime,
                        existingInterview.getPerformanceScore(),
                        existingInterview.getFeedback()
                    );

                    // Ensure list is sorted before updating
                    interviewList.sort();
                    
                    boolean success = interviewList.update(updatedInterview);
                    if (success) {
                        // Sort again after update to maintain order
                        interviewList.sort();
                        interviewDao.saveToFile(interviewList);
                        System.out.println("Interview rescheduled successfully!");
                    } else {
                        System.out.println("Failed to reschedule interview. The interview is already done");
                    }
                } catch (Exception e) {
                    System.out.println("Invalid date/time format. Please use the format yyyy-MM-dd HH:mm");
                }
            } else {
                System.out.println("Invalid date/time or date is in the past. Please enter a future date and time.");
            }
        } else {
            System.out.println("\nInterview not found with ID: " + interviewId);
        }
    }

    public DoublyLinkedInterface<InterviewSchedule> filterInterviews() {
        String status = interviewUI.inputStatus();
        int applicantId = interviewUI.inputApplicantId();
        int jobId = interviewUI.inputJobId();

        DoublyLinkedInterface<InterviewSchedule> filtered = new DoublyLinkedList<>();
        for (int i = 0; i < interviewList.getNumberOfEntries(); i++) {
            InterviewSchedule interview = interviewList.getEntry(i);
            if ((status.isEmpty() || interview.getStatus().equalsIgnoreCase(status)) &&
                (applicantId == 0 || interview.getApplicantId() == applicantId) &&
                (jobId == 0 || interview.getJobId() == jobId)) {
                filtered.add(interview);
            }
        }

        if (filtered.getNumberOfEntries() == 0) {
            System.out.println("No interviews matched.");
        }

        filtered.sort();
        return filtered;
    }

    private InterviewSchedule findInterviewById(int id) {
        for (int i = 0; i < interviewList.getNumberOfEntries(); i++) {
            InterviewSchedule interview = interviewList.getEntry(i);
            if (interview.getId() == id) {
                return interview;
            }
        }
        return null;
    }

    private boolean validateDateTime(String dateTimeStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            LocalDateTime interviewDateTime = LocalDateTime.parse(dateTimeStr, formatter);
            return !interviewDateTime.isBefore(LocalDateTime.now());
        } catch (Exception e) {
            return false;
        }
    }

    public String getAllInterviews() {
        StringBuilder result = new StringBuilder();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        
        // Create a new list for sorting by date
        DoublyLinkedList<InterviewSchedule> sortedByDate = new DoublyLinkedList<>();
        
        // Copy all interviews from the main list
        for (int i = 0; i < interviewList.getNumberOfEntries(); i++) {
            InterviewSchedule interview = interviewList.getEntry(i);
            sortedByDate.add(interview);
        }
        
        // Sort by date using the new comparison method
        sortedByDate.sort((a, b) -> a.compareByDateTime(b));
        
        // Format and append each interview
        for (int i = 0; i < sortedByDate.getNumberOfEntries(); i++) {
            InterviewSchedule interview = sortedByDate.getEntry(i);
            result.append(String.format("%d,%d,%d,%s,%s,%s,%.2f,%d,%s\n",
                interview.getId(),
                interview.getJobId(),
                interview.getApplicantId(),
                interview.getInterviewDateTime().format(formatter),
                interview.getLocation(),
                interview.getStatus(),
                interview.getMatchScore(),
                interview.getPerformanceScore(),
                interview.getFeedback()));
        }
        
        return result.toString();
    }

    public DoublyLinkedInterface<InterviewSchedule> getInterviewList() {
        return interviewList;
    }

    public void runInterviewScheduleManagement() {
        int choice;
        do {
            interviewUI.displayMenu();
            choice = interviewUI.getMenuChoice();
            switch (choice) {
                case 1 -> scheduleNewInterview();
                case 2 -> updateInterviewStatus();
                case 3 -> rescheduleInterview();
                case 4 -> interviewUI.listAllInterviews(getAllInterviews());
                case 5 -> handleViewInterviewSubMenu();
                case 6 -> interviewUI.displayTopCandidatesByJob(getTopCandidatesByJob());
                case 7 -> deleteInterview();
                case 0 -> {
                }
                default -> ErrorMessageUI.displayInvalidChoiceMessage();
            }
        } while (choice != 0);
    }

    private void handleViewInterviewSubMenu() {
        int subChoice;
        do {
            interviewUI.displayViewInterviewSubMenu();
            subChoice = interviewUI.getMenuChoice();
            switch (subChoice) {
                case 1:
                    interviewUI.listFilteredInterviews(filterInterviews());
                    break;
                case 2:
                    String status = interviewUI.inputStatus();
                    interviewUI.listFilteredInterviews(getInterviewsByStatus(status));
                    break;
                case 3:
                    int jobId = interviewUI.inputJobId();
                    interviewUI.listFilteredInterviews(getInterviewsByJob(jobId));
                    break;
                case 4:
                    int candidateId = interviewUI.inputApplicantId();
                    interviewUI.displayInterviewsByCandidate(getInterviewsByApplicant(candidateId), candidateId);
                    break;
                case 5:
                    System.out.print("Enter number of matches to display: ");
                    try {
                        int limit = Integer.parseInt(scanner.nextLine().trim());
                        if (limit <= 0) {
                            System.out.println("Please enter a positive number.");
                            break;
                        }
                        interviewUI.displayTopMatches(getTopMatches(limit), limit);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input. Please enter a valid number.");
                    }
                    break;
                case 0:
                    break;
                default:
                    ErrorMessageUI.displayInvalidChoiceMessage();
            }
        } while (subChoice != 0);
    }

    public void viewInterviewReport() {
        System.out.println("\n=== Interview Schedule Report ===");
        System.out.println("----------------------------------------");
        
        // Count interviews by status
        int pending = 0, completed = 0, cancelled = 0, successful = 0, unsuccessful = 0;
        double totalMatchScore = 0;
        double totalPerformanceScore = 0;
        
        for (int i = 0; i < interviewList.getNumberOfEntries(); i++) {
            InterviewSchedule interview = interviewList.getEntry(i);
            switch (interview.getStatus()) {
                case "PENDING":
                    pending++;
                    break;
                case "COMPLETED":
                    completed++;
                    totalMatchScore += interview.getMatchScore();
                    totalPerformanceScore += interview.getPerformanceScore();
                    break;
                case "CANCELLED":
                    cancelled++;
                    break;
                case "SUCCESSFUL":
                    successful++;
                    totalMatchScore += interview.getMatchScore();
                    totalPerformanceScore += interview.getPerformanceScore();
                    break;
                case "UNSUCCESSFUL":
                    unsuccessful++;
                    totalMatchScore += interview.getMatchScore();
                    totalPerformanceScore += interview.getPerformanceScore();
                    break;
            }
        }
        
        // Display statistics
        System.out.println("Total Interviews: " + interviewList.getNumberOfEntries());
        System.out.println("\nStatus Breakdown:");
        System.out.println("----------------------------------------");
        System.out.println("Pending: " + pending);
        System.out.println("Completed: " + completed);
        System.out.println("Cancelled: " + cancelled);
        System.out.println("Successful: " + successful);
        System.out.println("Unsuccessful: " + unsuccessful);
        
        // Calculate and display success metrics
        int totalProcessed = completed + successful + unsuccessful;
        if (totalProcessed > 0) {
            double successRate = (double) successful / totalProcessed * 100;
            double avgMatchScore = totalMatchScore / totalProcessed;
            double avgPerformanceScore = totalPerformanceScore / totalProcessed;
            
            System.out.println("\nRecruitment Metrics:");
            System.out.println("----------------------------------------");
            System.out.printf("Success Rate: %.2f%%\n", successRate);
            System.out.printf("Average Match Score: %.2f\n", avgMatchScore);
            System.out.printf("Average Performance Score: %.2f\n", avgPerformanceScore);
        }
        
        // Display top performing candidates
        System.out.println("\nTop Performing Candidates:");
        System.out.println("----------------------------------------");
        displayTopPerformingCandidates(5); // Show top 5 candidates
        
        System.out.println("\nUpcoming Interviews:");
        System.out.println("----------------------------------------");
        displayUpcomingInterviews();
        
        System.out.println("----------------------------------------");
    }

    private void displayTopPerformingCandidates(int limit) {
        DoublyLinkedInterface<InterviewSchedule> sortedList = new DoublyLinkedList<>();
        
        // Copy completed and successful interviews
        for (int i = 0; i < interviewList.getNumberOfEntries(); i++) {
            InterviewSchedule interview = interviewList.getEntry(i);
            if (interview.getStatus().equals("COMPLETED") || 
                interview.getStatus().equals("SUCCESSFUL")) {
                sortedList.add(interview);
            }
        }

        if (sortedList.getNumberOfEntries() == 0) {
            System.out.println("No completed or successful interviews found.");
            return;
        }
        
        // Use the built-in sort method from DoublyLinkedList
        sortedList.sort();
        
        // Display top candidates
        System.out.println("\n=== Top " + limit + " Matches (Successful/Completed Only) ===");
        System.out.println("=".toString().repeat(74));
        System.out.printf("%-8s %-8s %-12s %-12s %-10s %-10s\n", 
                        "ID", "Job ID", "Candidate", "Status", "Score", "Time");
        System.out.println("=".toString().repeat(74));
        
        int count = Math.min(limit, sortedList.getNumberOfEntries());
        for (int i = 0; i < count; i++) {
            InterviewSchedule interview = sortedList.getEntry(i);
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

    private void displayUpcomingInterviews() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm");
        boolean hasUpcoming = false;
        
        // Get pending interviews and sort by date
        DoublyLinkedInterface<InterviewSchedule> pendingInterviews = new DoublyLinkedList<>();
        for (int i = 0; i < interviewList.getNumberOfEntries(); i++) {
            InterviewSchedule interview = interviewList.getEntry(i);
            if (interview.getStatus().equals("PENDING") && 
                interview.getInterviewDateTime().isAfter(now)) {
                pendingInterviews.add(interview);
            }
        }

        if (pendingInterviews.getNumberOfEntries() == 0) {
            System.out.println("No upcoming interviews scheduled.");
            return;
        }
        
        // Sort by date
        for (int i = 0; i < pendingInterviews.getNumberOfEntries(); i++) {
            for (int j = i + 1; j < pendingInterviews.getNumberOfEntries(); j++) {
                InterviewSchedule current = pendingInterviews.getEntry(i);
                InterviewSchedule next = pendingInterviews.getEntry(j);
                if (current.getInterviewDateTime().isAfter(next.getInterviewDateTime())) {
                    // Create temporary list for swap
                    DoublyLinkedInterface<InterviewSchedule> tempList = new DoublyLinkedList<>();
                    
                    // Copy elements before i
                    for (int k = 0; k < i; k++) {
                        tempList.add(pendingInterviews.getEntry(k));
                    }
                    
                    // Add swapped elements
                    tempList.add(next);
                    
                    // Copy elements between i and j
                    for (int k = i + 1; k < j; k++) {
                        tempList.add(pendingInterviews.getEntry(k));
                    }
                    
                    // Add the other swapped element
                    tempList.add(current);
                    
                    // Copy remaining elements
                    for (int k = j + 1; k < pendingInterviews.getNumberOfEntries(); k++) {
                        tempList.add(pendingInterviews.getEntry(k));
                    }
                    
                    // Update pendingInterviews
                    pendingInterviews = tempList;
                }
            }
        }
        
        // Display upcoming interviews
        for (int i = 0; i < pendingInterviews.getNumberOfEntries(); i++) {
            InterviewSchedule interview = pendingInterviews.getEntry(i);
            System.out.printf("Date: %s\n", interview.getInterviewDateTime().format(formatter));
            System.out.printf("   Applicant ID: %d, Job ID: %d\n", 
                            interview.getApplicantId(), 
                            interview.getJobId());
            System.out.printf("   Location: %s\n", interview.getLocation());
            System.out.printf("   Match Score: %.2f\n", interview.getMatchScore());
            System.out.println();
            hasUpcoming = true;
        }
    }

    private void sortById() {
        // Create a new sorted list
        DoublyLinkedList<InterviewSchedule> sortedList = new DoublyLinkedList<>();
        // Copy all interviews
        for (int i = 0; i < interviewList.getNumberOfEntries(); i++) {
            sortedList.add(interviewList.getEntry(i));
        }
        
        // Sort the list by ID
        sortedList.sort((a, b) -> Integer.compare(a.getId(), b.getId()));
        
        // Update the original list
        interviewList = sortedList;
    }

    public void deleteInterview() {
        int interviewId = interviewUI.inputInterviewId();
        if (interviewId <= 0) {
            System.out.println("Invalid interview ID.");
            return;
        }

        // First sort the list by ID to ensure binary search works correctly
        sortById();
        
        // Use binary search to find the interview
        int index = interviewList.binarySearch(interviewId);
        if (index == -1) {
            System.out.println("Interview with ID " + interviewId + " not found.");
            return;
        }

        InterviewSchedule interviewToDelete = interviewList.getEntry(index);

        // Show interview details before deletion
        System.out.println("\nDeleting the following interview:");
        System.out.println("----------------------------------------");
        System.out.println("Interview ID: " + interviewToDelete.getId());
        System.out.println("Applicant ID: " + interviewToDelete.getApplicantId());
        System.out.println("Job ID: " + interviewToDelete.getJobId());
        System.out.println("Status: " + interviewToDelete.getStatus());
        System.out.println("----------------------------------------");
        
        // Confirm deletion
        System.out.print("Are you sure you want to delete this interview? (Y/N): ");
        String confirm = scanner.nextLine().trim().toUpperCase();
        
        if (confirm.equals("Y")) {
            // Remove the interview using the ID
            boolean removed = interviewList.remove(interviewId);
            if (removed) {
                // Save the updated list to file
                interviewDao.saveToFile(interviewList);
                System.out.println("Interview with ID " + interviewId + " has been successfully deleted.");
            } else {
                System.out.println("Failed to delete interview. Please try again.");
            }
        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    public static void main(String[] args) {
        InterviewScheduleManagement ism = new InterviewScheduleManagement();
        ism.runInterviewScheduleManagement();
    }
} 