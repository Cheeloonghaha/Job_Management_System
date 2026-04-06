/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import boundary_.ApplicantManagementUI;
import adt.DoublyLinkedList;
import entity.Applicant;
import utility_.ErrorMessageUI;
import dao.ApplicantDao;
import dao.Applicant_Initializer;
import adt.DoublyLinkedInterface;

/**
 *
 * @author HP
 */
public class ApplicantManagement {

    private DoublyLinkedInterface<Applicant> applicantList = new DoublyLinkedList<>();
    private ApplicantManagementUI applicantUI = new ApplicantManagementUI();
    private ApplicantDao applicantDao = new ApplicantDao();

    public ApplicantManagement() {
        applicantList = applicantDao.retrieveFromFile();
        applicantUI = new ApplicantManagementUI();

        // If the list is empty, initialize with sample data
        if (applicantList.getNumberOfEntries() == 0) {
            new Applicant_Initializer();
            applicantList = applicantDao.retrieveFromFile();
        }
    }

    // ADD
    public void addNewApplicant() {
        Applicant newApplicant = applicantUI.inputApplicantDetails();
        // ID is auto-assigned by the Applicant class constructor
        applicantList.add(newApplicant);
        // Save changes to file
        applicantDao.saveToFile(applicantList);
        // Refresh the list after adding
        applicantList = applicantDao.retrieveFromFile();

    }

    // REMOVE
    public void removeApplicant() {
        int applicantId = applicantUI.inputApplicantId();
        Applicant toRemove = findApplicantById(applicantId);

        if (toRemove != null) {
            boolean success = applicantList.remove(applicantId);
            if (success) {
                applicantDao.saveToFile(applicantList);
                System.out.println("\nApplicant removed.");
            } else {
                System.out.println("Failed to remove applicant.");
            }
        } else {
            System.out.println("Applicant not found.");
        }
    }

    // UPDATE
    public void updateApplicant() {
        System.out.println("Select Applicant to update");
        int applicantId = applicantUI.inputApplicantId();
        Applicant existinApplicant = findApplicantById(applicantId);

        if (existinApplicant != null) {
            Applicant updatedApplicant = applicantUI.inputApplicantDetails();
            updatedApplicant.setId(applicantId); // Ensure ID remains the same
            boolean success = applicantList.update(updatedApplicant);
            if (success) {
                applicantList.sort();
                applicantDao.saveToFile(applicantList);
                System.out.println("Applicant updated successfully!");
            } else {
                System.out.println("Update failed.");
            }
        } else {
            System.out.println("\nJob not found with ID: " + applicantId);
        }
    }

    // FILTER
    public DoublyLinkedInterface<Applicant> filterApplicants() {
        String location = applicantUI.inputLocation();
        String jobType = applicantUI.inputJobType();

        DoublyLinkedInterface<Applicant> filtered = new DoublyLinkedList<>();
        for (int i = 0; i < applicantList.getNumberOfEntries(); i++) {
            Applicant a = applicantList.getEntry(i);
            if ((location.isEmpty() || a.getLocation().equalsIgnoreCase(location))
                    && (jobType.isEmpty() || a.getDesiredJobType().equalsIgnoreCase(jobType))) {
                filtered.add(a);
            }
        }

        if (filtered.getNumberOfEntries() == 0) {
            System.out.println("No applicants matched.");
        }

        filtered.sort();
        return filtered;
    }

    private Applicant findApplicantById(int id) {
        for (int i = 0; i < applicantList.getNumberOfEntries(); i++) {
            Applicant a = applicantList.getEntry(i);
            if (a.getId() == id) {
                return a;
            }
        }
        return null;
    }

    public String getAllApplicants() {
        applicantList.sort();
        return applicantList.displayAll();
    }

    public DoublyLinkedInterface<Applicant> getApplicantList() {
        return applicantList;
    }

    public Object[] prepareApplicantReportData() {
        int totalApplicants = applicantList.getNumberOfEntries();

        // Create lists to store unique locations and job types
        DoublyLinkedInterface<String> uniqueLocations = new DoublyLinkedList<>();
        DoublyLinkedInterface<String> uniqueJobTypes = new DoublyLinkedList<>();
        DoublyLinkedInterface<Integer> locationCounts = new DoublyLinkedList<>();
        DoublyLinkedInterface<Integer> jobTypeCounts = new DoublyLinkedList<>();
        DoublyLinkedInterface<String> applicantNames = new DoublyLinkedList<>();

        // First pass: collect unique locations and job types
        for (int i = 0; i < applicantList.getNumberOfEntries(); i++) {
            Applicant a = applicantList.getEntry(i);
            String location = a.getLocation();
            String jobType = a.getDesiredJobType();

            if (!uniqueLocations.contains(location)) {
                uniqueLocations.add(location);
            }
            if (!uniqueJobTypes.contains(jobType)) {
                uniqueJobTypes.add(jobType);
            }
            applicantNames.add(a.getName());
        }

        // Second pass: count occurrences
        for (int i = 0; i < uniqueLocations.getNumberOfEntries(); i++) {
            String location = uniqueLocations.getEntry(i);
            int count = 0;
            for (int j = 0; j < applicantList.getNumberOfEntries(); j++) {
                if (applicantList.getEntry(j).getLocation().equals(location)) {
                    count++;
                }
            }
            locationCounts.add(count);
        }

        for (int i = 0; i < uniqueJobTypes.getNumberOfEntries(); i++) {
            String jobType = uniqueJobTypes.getEntry(i);
            int count = 0;
            for (int j = 0; j < applicantList.getNumberOfEntries(); j++) {
                if (applicantList.getEntry(j).getDesiredJobType().equals(jobType)) {
                    count++;
                }
            }
            jobTypeCounts.add(count);
        }

        return new Object[]{totalApplicants, uniqueLocations, locationCounts, uniqueJobTypes, jobTypeCounts, applicantNames};
    }

    // ------------------------------------------------------------------------------------
    public void runApplicantManagement() {
        int choice;
        do {
            choice = applicantUI.getMenuChoice();
            switch (choice) {
                case 0:
                    ErrorMessageUI.displayExitMessage();
                    break;
                case 1:
                    addNewApplicant();
                    applicantUI.listAllApplicants(getAllApplicants());
                    break;
                case 2:
                    removeApplicant();
                    applicantUI.listAllApplicants(getAllApplicants());
                    break;
                case 3:
                    updateApplicant();
                    applicantUI.listAllApplicants(getAllApplicants());
                    break;
                case 4:
                    applicantUI.listFilteredApplicants(filterApplicants());
                    break;
                case 5:
                    applicantUI.listAllApplicants(getAllApplicants());
                    break;
                case 6:
                    Object[] applicantReportData = prepareApplicantReportData();
                    applicantUI.displayApplicantReport(applicantReportData);
                    break;
                default:
                    ErrorMessageUI.displayInvalidChoiceMessage();
            }
        } while (choice != 0);
    }

    public static void main(String[] args) {
        ApplicantManagement am = new ApplicantManagement();
        am.runApplicantManagement();
    }
}
