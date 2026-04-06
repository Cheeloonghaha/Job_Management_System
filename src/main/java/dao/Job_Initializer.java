package dao;

import adt.DoublyLinkedList;
import entity.Job;
import entity.Skills;
import adt.DoublyLinkedInterface;

public class Job_Initializer {

    private DoublyLinkedInterface<Job> jobList;

    public Job_Initializer() {
        this.jobList = new DoublyLinkedList<>();
        initializeJobs();
        // Save initialized data to file
        JobDao dao = new JobDao();
        dao.saveToFile(this.jobList);
    }

    // For testing purposes
    public static void main(String[] args) {
        // Create initializer which will automatically save data through constructor
        // Job_Initializer j = new Job_Initializer();

        // Create a new DAO instance to verify the save by retrieving the data
        JobDao dao = new JobDao();
        DoublyLinkedInterface<Job> savedList = dao.retrieveFromFile();

        // Verify data was saved by retrieving and displaying the count
        System.out.println("Successfully saved " + savedList.getNumberOfEntries() + " jobs to file.");
    }

    private void initializeJobs() {
        // Create skills lists for each job type
        DoublyLinkedList<Skills> softwareEngineerSkills = new DoublyLinkedList<>();
        softwareEngineerSkills.add(new Skills("Java", 5, 3));
        softwareEngineerSkills.add(new Skills("Python", 4, 2));
        softwareEngineerSkills.add(new Skills("SQL", 3, 2));

        DoublyLinkedList<Skills> dataScientistSkills = new DoublyLinkedList<>();
        dataScientistSkills.add(new Skills("Machine Learning", 5, 3));
        dataScientistSkills.add(new Skills("Python", 5, 3));
        dataScientistSkills.add(new Skills("Statistics", 4, 2));

        DoublyLinkedList<Skills> backendSkills = new DoublyLinkedList<>();
        backendSkills.add(new Skills("Node.js", 5, 3));
        backendSkills.add(new Skills("Database Design", 4, 2));
        backendSkills.add(new Skills("RESTful APIs", 5, 3));

        DoublyLinkedList<Skills> frontendSkills = new DoublyLinkedList<>();
        frontendSkills.add(new Skills("JavaScript", 5, 3));
        frontendSkills.add(new Skills("React", 4, 3));
        frontendSkills.add(new Skills("HTML/CSS", 3, 2));

        DoublyLinkedList<Skills> pmSkills = new DoublyLinkedList<>();
        pmSkills.add(new Skills("Project Planning", 5, 3));
        pmSkills.add(new Skills("Agile Methodologies", 4, 3));
        pmSkills.add(new Skills("Team Leadership", 5, 3));

        DoublyLinkedList<Skills> uiuxSkills = new DoublyLinkedList<>();
        uiuxSkills.add(new Skills("Figma", 5, 3));
        uiuxSkills.add(new Skills("User Research", 4, 2));
        uiuxSkills.add(new Skills("Wireframing", 4, 2));

        DoublyLinkedList<Skills> devopsSkills = new DoublyLinkedList<>();
        devopsSkills.add(new Skills("Docker", 5, 3));
        devopsSkills.add(new Skills("CI/CD", 4, 3));
        devopsSkills.add(new Skills("Cloud Platforms", 3, 2));

        DoublyLinkedList<Skills> networkSkills = new DoublyLinkedList<>();
        networkSkills.add(new Skills("Network Security", 5, 3));
        networkSkills.add(new Skills("Cisco Technologies", 4, 2));
        networkSkills.add(new Skills("Troubleshooting", 3, 2));

        DoublyLinkedList<Skills> mobileSkills = new DoublyLinkedList<>();
        mobileSkills.add(new Skills("Android Development", 5, 3));
        mobileSkills.add(new Skills("iOS Development", 4, 3));
        mobileSkills.add(new Skills("Mobile UI Design", 3, 2));

        DoublyLinkedList<Skills> testerSkills = new DoublyLinkedList<>();
        testerSkills.add(new Skills("Test Automation", 4, 2));
        testerSkills.add(new Skills("Manual Testing", 5, 3));
        testerSkills.add(new Skills("Bug Tracking", 3, 2));

        // job 1000 (Kuala Lumpur, Internship, 1, Java, Python, SQL)
        jobList.add(new Job("Software Engineer", "TechCorp", "Kuala Lumpur", "Internship", 3000, 8000, 1,
                softwareEngineerSkills));
        // job 1001 (penange,Full-Time, 0, Maching Learning, Python, Statistic)
        jobList.add(new Job("Data Scientist", "DataWorks", "Penang", "Full-Time", 3500, 10000, 0, dataScientistSkills));
        // job 1002 (Johor, Internship, 1, Node.js, Database Design, RESTful APIs)
        jobList.add(new Job("Backend Developer", "SoftSolutions", "Johor", "Internship", 2500, 7500, 1, backendSkills));
        // job 1003 (Selangor, Full-Time, 0, JavaScript, React, HTML/CSS)
        jobList.add(new Job("Frontend Developer", "WebTech", "Selangor", "Full-Time", 1500, 9500, 0, frontendSkills));
        // job 1004 (Kuala Lumpur, Full-Time, 5, Project Planning, Agile Methodologies,
        // Team Leadership)
        jobList.add(new Job("Project Manager", "Global Inc.", "Kuala Lumpur", "Full-Time", 8000, 12000, 5, pmSkills));
        // job 1005 (Melaka, Full-Time, 2, Figma, User Research, Wireframing)
        jobList.add(new Job("UI/UX Designer", "Designify", "Melaka", "Full-Time", 4000, 7000, 2, uiuxSkills));
        // job 1006 (Sabah, Full-Time, 1, Docker, CI/CD, Cloud Platforms)
        jobList.add(new Job("DevOps Engineer", "CloudTech", "Sabah", "Full-Time", 6500, 11000, 1, devopsSkills));
        // job 1007 (Sarawak, Internship, 0, Network Security, Cisco Technologies,
        // Troubleshooting)
        jobList.add(new Job("Network Engineer", "NetSecure", "Sarawak", "Internship", 5500, 9000, 0, networkSkills));
        // job 1008 (Negeri Sembilan, Full-Time, 1, Android Development, iOS
        // Development, Mobile UI Design)
        jobList.add(new Job("Mobile App Developer", "AppMasters", "Selangor", "Full-Time", 7000, 11000, 1,
                frontendSkills));
        // job 1009 (Kedah, Internship, 0, Test Automation, Manual Testing, Bug
        // Tracking)
        jobList.add(new Job("Software Tester", "TestPro", "Kuala Lumpur", "Internship", 3000, 5000, 0, softwareEngineerSkills));
    }

}