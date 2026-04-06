/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import java.io.Serializable;

import adt.DoublyLinkedList;

/**
 *
 * @author bosco
 */
public class Applicant implements Comparable<Applicant>, Serializable {

    private static int lastApplicantId = 2000;
    private int applicantId;
    private String name;
    private String email;
    private String qualifications;
    private int score; // Interview score (0-100)
    private String location; // e.g., "Kuala Lumpur"
    private String desiredJobType; // e.g., "Full-Time", "Internship"
    private int yearsExperience;
    private DoublyLinkedList<Skills> skills; // e.g., ["Java", "SQL", "Communication"]
    private static final long serialVersionUID = 1L;

    // Static method to update lastApplicantId
    public static void updateLastApplicantId(int id) {
        if (id >= lastApplicantId) {
            lastApplicantId = id + 1;
        }
    }

    // Constructors
    // new Applicant(name, email, qualifications, location, jobType, skills);
    public Applicant(String name, String email, String qualifications, String location, String desiredJobType,
            int yearsExperience, DoublyLinkedList<Skills> skills) {
        this.applicantId = lastApplicantId++;
        this.name = name;
        this.email = email;
        this.qualifications = qualifications;
        this.score = 0;
        this.location = location;
        this.desiredJobType = desiredJobType;
        this.yearsExperience = yearsExperience;
        this.skills = skills;
    }

    public Applicant(int applicantId, String name, String email, String qualifications, int score, String location,
            String desiredJobType, int yearsExperience, DoublyLinkedList<Skills> skills) {
        this.applicantId = applicantId;
        this.name = name;
        this.email = email;
        this.qualifications = qualifications;
        this.score = score;
        this.location = location;
        this.desiredJobType = desiredJobType;
        this.yearsExperience = yearsExperience;
        this.skills = skills;
    }

    @Override
    public String toString() {
        String skillList = "";
        for (int i = 0; i < skills.getNumberOfEntries(); i++) {
            skillList += skills.getEntry(i).toStringSimple();
        }

        return "--------------------------------------------------------"
                +"\nApplicant ID: " + applicantId
                + "\nName: " + name
                + "\nEmail: " + email
                + "\nQualifications: " + qualifications
                + "\nScore: " + score
                + "\nLocation: " + location
                + "\nDesired Job Type: " + desiredJobType
                + "\nYears of Experience in your field: " + yearsExperience
                + "\nSkills: " + skillList + "\n" 
                + "--------------------------------------------------------\n";
    }

    @Override
    public int compareTo(Applicant other) {
        return Integer.compare(this.applicantId, other.applicantId); // Sort by score accending order
    }

    // Getters and setters
    public int getId() {
        return applicantId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getQualifications() {
        return qualifications;
    }

    public int getScore() {
        return score;
    }

    public String getLocation() {
        return location;
    }

    public String getDesiredJobType() {
        return desiredJobType;
    }

    public DoublyLinkedList<Skills> getSkills() {
        return skills;
    }

    public int getYearsExperience() {
        return yearsExperience;
    }

    public void setId(int applicantId) {
        this.applicantId = applicantId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setQualifications(String qualifications) {
        this.qualifications = qualifications;
    }

    public void setScore(int score) {
        if (score >= 0 && score <= 100) {
            this.score = score;
        }
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setDesiredJobType(String desiredJobType) {
        this.desiredJobType = desiredJobType;
    }

    public void setSkills(DoublyLinkedList<Skills> skills) {
        this.skills = skills;
    }

    public void setYearsExperience(int yearsExperience) {
        this.yearsExperience = yearsExperience;
    }

    // new added for matching
    public Skills getSkillByName(String name) {
        for (int i = 0; i < skills.getNumberOfEntries(); i++) {
            Skills s = skills.getEntry(i);
            if (s.getName().equalsIgnoreCase(name)) {
                return s;
            }
        }
        return null;
    }

}
