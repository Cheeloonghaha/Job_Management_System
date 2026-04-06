package dao;

import adt.DoublyLinkedList;
import entity.Applicant;
import entity.Skills;
import adt.DoublyLinkedInterface;

public class Applicant_Initializer {
    private DoublyLinkedInterface<Applicant> applicantList;

    public Applicant_Initializer() {
        this.applicantList = new DoublyLinkedList<>();
        initializeSampleData();
        // Save initialized data to file
        ApplicantDao dao = new ApplicantDao();
        dao.saveToFile(this.applicantList);
    }

    // For testing purposes (printing the ApplicatList)
    public static void main(String[] args) {
        // Create initializer which will automatically save data through constructor
        // Applicant_Initializer a = new Applicant_Initializer();

        // Create a new DAO instance to verify the save by retrieving the data
        ApplicantDao dao = new ApplicantDao();
        DoublyLinkedInterface<Applicant> savedList = dao.retrieveFromFile();

        // Verify data was saved by retrieving and displaying the count
        System.out.println("Successfully saved " + savedList.getNumberOfEntries() + " applicants to file.");
    }

    private void initializeSampleData() {
        // Alice Tan - CS Graduate with programming skills
        DoublyLinkedList<Skills> aliceSkills = new DoublyLinkedList<>();
        aliceSkills.add(new Skills("Java", 4, 3));
        aliceSkills.add(new Skills("Python", 3, 2));
        aliceSkills.add(new Skills("SQL", 3, 2));
        this.applicantList.add(new Applicant("Alice Tan", "alice@email.com", "Bachelor in CS", "Kuala Lumpur",
                "Internship", 2, aliceSkills));

        // Ben Lim - IT Support with technical skills
        DoublyLinkedList<Skills> benSkills = new DoublyLinkedList<>();
        benSkills.add(new Skills("JavaScript", 4, 3));
        benSkills.add(new Skills("React", 3, 2));
        benSkills.add(new Skills("HTML/CSS", 4, 2));
        this.applicantList
                .add(new Applicant("Ben Lim", "ben@email.com", "Diploma in IT", "Selangor", "Full-Time", 3, benSkills));

        // Cindy Wong - AI Specialist
        DoublyLinkedList<Skills> cindySkills = new DoublyLinkedList<>();
        cindySkills.add(new Skills("Java", 4, 3));
        cindySkills.add(new Skills("Python", 4, 3));
        cindySkills.add(new Skills("SQL", 4, 3));
        this.applicantList.add(new Applicant("Cindy Wong", "cindy@email.com", "Masters in AI", "Kuala Lumpur", "Internship",
                1, cindySkills));

        // Daniel Lee - Software Engineer
        DoublyLinkedList<Skills> danielSkills = new DoublyLinkedList<>();
        danielSkills.add(new Skills("Java", 4, 3));
        danielSkills.add(new Skills("Python", 3, 2));
        danielSkills.add(new Skills("SQL", 3, 3));
        danielSkills.add(new Skills("Machine Learning", 3, 3));
        this.applicantList.add(new Applicant("Daniel Lee", "daniel@email.com", "Bachelor in Software Engineering",
                "Kuala Lumpur", "Internship", 2, danielSkills));

        // Elaine Chua - Information Systems
        DoublyLinkedList<Skills> elaineSkills = new DoublyLinkedList<>();
        elaineSkills.add(new Skills("JavaScript", 3, 2));
        elaineSkills.add(new Skills("React", 3, 2));
        elaineSkills.add(new Skills("HTML/CSS", 2, 1));
        this.applicantList.add(new Applicant("Elaine Chua", "elaine@email.com", "Diploma in Information Systems",
                "Selangor", "Full-Time", 0, elaineSkills));

        // Farid Rahman - Cybersecurity Expert
        DoublyLinkedList<Skills> faridSkills = new DoublyLinkedList<>();
        faridSkills.add(new Skills("Network Security", 4, 3));
        faridSkills.add(new Skills("Penetration Testing", 4, 3));
        faridSkills.add(new Skills("Security Analysis", 4, 3));
        this.applicantList.add(new Applicant("Farid Rahman", "farid@email.com", "Masters in Cybersecurity", "Kedah",
                "Full-Time", 0, faridSkills));

        // Grace Teo - Data Scientist
        DoublyLinkedList<Skills> graceSkills = new DoublyLinkedList<>();
        graceSkills.add(new Skills("Data Analysis", 3, 2));
        graceSkills.add(new Skills("R Programming", 3, 2));
        graceSkills.add(new Skills("Statistical Analysis", 3, 2));
        this.applicantList.add(new Applicant("Grace Teo", "grace@email.com", "Bachelor in Data Science", "Penang",
                "Internship", 1, graceSkills));

        // Haziq Salleh - AI Developer
        DoublyLinkedList<Skills> haziqSkills = new DoublyLinkedList<>();
        haziqSkills.add(new Skills("Deep Learning", 4, 3));
        haziqSkills.add(new Skills("TensorFlow", 3, 2));
        haziqSkills.add(new Skills("Python", 4, 3));
        this.applicantList.add(new Applicant("Haziq Salleh", "haziq@email.com", "Bachelor in AI", "Sabah", "Internship",
                2, haziqSkills));

        // Ivy Tan - Multimedia Designer
        DoublyLinkedList<Skills> ivySkills = new DoublyLinkedList<>();
        ivySkills.add(new Skills("Graphic Design", 3, 2));
        ivySkills.add(new Skills("UI/UX Design", 3, 2));
        ivySkills.add(new Skills("Adobe Creative Suite", 3, 2));
        this.applicantList.add(new Applicant("Ivy Tan", "ivy@email.com", "Diploma in Multimedia", "Sarawak",
                "Internship", 0, ivySkills));

        // Jason Foo - Network Engineer
        DoublyLinkedList<Skills> jasonSkills = new DoublyLinkedList<>();
        jasonSkills.add(new Skills("Network Administration", 4, 3));
        jasonSkills.add(new Skills("Cloud Computing", 3, 2));
        jasonSkills.add(new Skills("Network Security", 3, 2));
        this.applicantList.add(new Applicant("Jason Foo", "jason@email.com", "Masters in Computer Networks",
                "Negeri Sembilan", "Internship", 0, jasonSkills));

        // Additional sample applicants
        // Karen Lim - Web Developer
        DoublyLinkedList<Skills> karenSkills = new DoublyLinkedList<>();
        karenSkills.add(new Skills("HTML/CSS", 4, 3));
        karenSkills.add(new Skills("JavaScript", 4, 3));
        karenSkills.add(new Skills("React", 3, 2));
        this.applicantList.add(new Applicant("Karen Lim", "karen@email.com", "Diploma in Web Development",
                "Kuala Lumpur", "Full-Time", 2, karenSkills));

        // Michael Ng - Cloud Engineer
        DoublyLinkedList<Skills> michaelSkills = new DoublyLinkedList<>();
        michaelSkills.add(new Skills("Cloud Computing", 4, 3));
        michaelSkills.add(new Skills("Network Security", 3, 2));
        michaelSkills.add(new Skills("Cloud Platforms", 3, 2));
        this.applicantList.add(new Applicant("Michael Ng", "michael@email.com", "Bachelor in Cloud Computing",
                "Selangor", "Full-Time", 3, michaelSkills));

        // Nancy Yeoh - Mobile Developer
        DoublyLinkedList<Skills> nancySkills = new DoublyLinkedList<>();
        nancySkills.add(new Skills("UI/UX Design", 4, 3));
        nancySkills.add(new Skills("Figma", 3, 2));
        nancySkills.add(new Skills("Android Development", 3, 2));
        this.applicantList.add(new Applicant("Nancy Yeoh", "nancy@email.com", "Bachelor in Mobile Computing", "Penang",
                "Full-Time", 2, nancySkills));

        // Oscar Tan - Data Engineer
        DoublyLinkedList<Skills> oscarSkills = new DoublyLinkedList<>();
        oscarSkills.add(new Skills("Statistics", 4, 3));
        oscarSkills.add(new Skills("Machine Learning", 3, 2));
        oscarSkills.add(new Skills("R Programming", 3, 2));
        this.applicantList.add(new Applicant("Oscar Tan", "oscar@email.com", "Masters in Data Engineering", "Johor",
                "Full-Time", 1, oscarSkills));

        // Pauline Lim - UX Researcher
        DoublyLinkedList<Skills> paulineSkills = new DoublyLinkedList<>();
        paulineSkills.add(new Skills("JavaScript", 4, 3));
        paulineSkills.add(new Skills("UI/UX Design", 3, 2));
        paulineSkills.add(new Skills("Wireframing", 3, 2));
        this.applicantList.add(new Applicant("Pauline Lim", "pauline@email.com",
                "Bachelor in Human-Computer Interaction", "Melaka", "Internship", 1, paulineSkills));
    }

}
