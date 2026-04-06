/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package control;

import boundary_.JobManagementUI;
import adt.DoublyLinkedList;
import entity.Job;
import utility_.ErrorMessageUI;
import dao.JobDao;
import dao.Job_Initializer;
import adt.DoublyLinkedInterface;

/**
 *
 * @author joelf
 */

// Notes:
// add job, remove job, update, filter

public class JobManagement {

    private DoublyLinkedInterface<Job> jobList = new DoublyLinkedList<>();
    private JobManagementUI jobUI = new JobManagementUI();
    private JobDao jobDao = new JobDao();

    public JobManagement() {
        jobList = jobDao.retrieveFromFile();
        jobUI = new JobManagementUI();

        // If the list is empty, initialize with sample data
        if (jobList.getNumberOfEntries() == 0) {
            new Job_Initializer();
            jobList = jobDao.retrieveFromFile();
        }
    }

    // ADD FUNCTION
    public void addNewJob() {
        Job newJob = jobUI.inputJobDetails();
        jobList.add(newJob);
        // Save changes to file
        jobDao.saveToFile(jobList);
        // No need to reload from file here as we already have the updated list
        jobList.sort();
    }

    // REMOVE FUNCTION
    public void removeJob() {
        int jobId = jobUI.inputJobId();
        Job toRemove = findJobById(jobId);

        if (toRemove != null) {
            boolean success = jobList.remove(jobId);
            if (success) {
                jobDao.saveToFile(jobList);
                System.out.println("\nJob removed successfully.");
            } else {
                System.out.println("Failed to remove job.");
            }
        } else {
            System.out.println("Job not found.");
        }
    }

    // Helper Method(for remove, update) - to find job by jobId
    private Job findJobById(int id) {
        for (int i = 0; i < jobList.getNumberOfEntries(); i++) {
            Job j = jobList.getEntry(i);
            if (j.getId() == id) {
                return j;
            }
        }
        return null;
    }

    // UPDATE FUNCTION -- after update display jobs inorder sequence
    public void updateJob() {
        System.out.println("Select Job to update");
        int jobId = jobUI.inputJobId();
        Job existingJob = findJobById(jobId);

        if (existingJob != null) {

            Job updatedJob = jobUI.inputJobDetails();
            updatedJob.setId(jobId); // Ensure ID remains the same
            boolean success = jobList.update(updatedJob);
            if (success) {
                jobList.sort();
                jobDao.saveToFile(jobList);
                System.out.println("Job updated successfully!");
            } else {
                System.out.println("Update failed.");
            }
        } else {
            System.out.println("\nJob not found with ID: " + jobId);
        }
    }

    // FILTER FUNCTION - displaying issue
    public DoublyLinkedInterface<Job> filterJobs() {
        String location = jobUI.inputLocation();
        String jobType = jobUI.inputJobType();

        DoublyLinkedInterface<Job> filtered = new DoublyLinkedList<>();
        for (int i = 0; i < jobList.getNumberOfEntries(); i++) {
            Job j = jobList.getEntry(i);
            if ((j.getLocation().equalsIgnoreCase(location))
                    && (j.getJobType().equalsIgnoreCase(jobType))) {
                filtered.add(j);
            }
        }

        if (filtered.getNumberOfEntries() == 0) {
            System.out.println("No jobs matched the criteria.");
        }

        filtered.sort();
        return filtered;
    }

    public String getAllJobs() {
        jobList.sort();
        return jobList.displayAll();
    }

    public DoublyLinkedInterface<Job> getFilteredJobs() {
        return filterJobs(); // no need to loop or build string here
    }

    public DoublyLinkedInterface<Job> getJobList() {
        return jobList;
    }

    public void reloadJobsFromFile() {
        jobList = jobDao.retrieveFromFile();
    }

    public Object[] prepareJobReportData() {
        int totalJobs = jobList.getNumberOfEntries();

        // Create lists to store unique locations and job types
        DoublyLinkedInterface<String> uniqueLocations = new DoublyLinkedList<>();
        DoublyLinkedInterface<String> uniqueJobTypes = new DoublyLinkedList<>();
        DoublyLinkedInterface<Integer> locationCounts = new DoublyLinkedList<>();
        DoublyLinkedInterface<Integer> jobTypeCounts = new DoublyLinkedList<>();
        DoublyLinkedInterface<String> jobTitles = new DoublyLinkedList<>();

        // First pass: collect unique locations and job types
        for (int i = 0; i < jobList.getNumberOfEntries(); i++) {
            Job j = jobList.getEntry(i);
            String location = j.getLocation();
            String jobType = j.getJobType();

            if (!uniqueLocations.contains(location)) {
                uniqueLocations.add(location);
            }
            if (!uniqueJobTypes.contains(jobType)) {
                uniqueJobTypes.add(jobType);
            }
            jobTitles.add(j.getTitle());
        }

        // Second pass: count occurrences
        for (int i = 0; i < uniqueLocations.getNumberOfEntries(); i++) {
            String location = uniqueLocations.getEntry(i);
            int count = 0;
            for (int j = 0; j < jobList.getNumberOfEntries(); j++) {
                if (jobList.getEntry(j).getLocation().equals(location)) {
                    count++;
                }
            }
            locationCounts.add(count);
        }

        for (int i = 0; i < uniqueJobTypes.getNumberOfEntries(); i++) {
            String jobType = uniqueJobTypes.getEntry(i);
            int count = 0;
            for (int j = 0; j < jobList.getNumberOfEntries(); j++) {
                if (jobList.getEntry(j).getJobType().equals(jobType)) {
                    count++;
                }
            }
            jobTypeCounts.add(count);
        }

        return new Object[]{totalJobs, uniqueLocations, locationCounts, uniqueJobTypes, jobTypeCounts, jobTitles};
    }

    // --------------------------------------------------
    public void runJobManagement() {
        int choice;
        do {
            choice = jobUI.getMenuChoice();
            switch (choice) {
                case 0:
                    ErrorMessageUI.displayExitMessage();
                    break;
                case 1:
                    addNewJob();
                    jobUI.listAllJobs(getAllJobs());
                    break;
                case 2:
                    removeJob();
                    jobUI.listAllJobs(getAllJobs());
                    break;
                case 3:
                    updateJob();
                    jobUI.listAllJobs(getAllJobs());
                    break;
                case 4:
                    jobUI.listFilteredJobs(filterJobs());
                    break;
                case 5:
                    jobUI.listAllJobs(getAllJobs());
                    break;
                case 6:
                    Object[] jobReportData = prepareJobReportData();
                    jobUI.displayJobReport(jobReportData);
                    break;
                default:
                    ErrorMessageUI.displayInvalidChoiceMessage();
            }
        } while (choice != 0);
    }

    public static void main(String[] args) {
        JobManagement jm = new JobManagement();
        jm.runJobManagement();
    }
}
