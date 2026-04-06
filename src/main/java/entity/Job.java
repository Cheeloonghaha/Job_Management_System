/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import java.io.Serializable;

import adt.DoublyLinkedList;

/**
 *
 * @author joelf
 */

public class Job implements Comparable<Job>, Serializable {
    private static int lastJobId = 1000; // firsdt jobId

    private int jobId;
    private String title;
    private String company;
    private String location;
    private String jobType; // Full-Time or Internship
    private double minSalary;
    private double maxSalary;
    private int requiredExperience; // in years
    private DoublyLinkedList<Skills> requiredSkills;
    private static final long serialVersionUID = 1L;

    /// constructors
    public Job(String title, String company, String location, String jobType, double minSalary, double maxSalary,
            int requiredExperience, DoublyLinkedList<Skills> requiredSkills) {
        this.jobId = lastJobId++;
        this.title = title;
        this.company = company;
        this.location = location;
        this.jobType = jobType;
        this.minSalary = minSalary;
        this.maxSalary = maxSalary;
        this.requiredExperience = requiredExperience;
        this.requiredSkills = requiredSkills;
    }

    public Job(int jobId, String title, String company, String location, String jobType, double minSalary,
            double maxSalary, int requiredExperience, DoublyLinkedList<Skills> requiredSkills) {
        this.jobId = jobId;
        this.title = title;
        this.company = company;
        this.location = location;
        this.jobType = jobType;
        this.minSalary = minSalary;
        this.maxSalary = maxSalary;
        this.requiredExperience = requiredExperience;
        this.requiredSkills = requiredSkills;
    }

    @Override
    public String toString() {
        String skillList = "";
        for (int i = 0; i < requiredSkills.getNumberOfEntries(); i++) {
            skillList += requiredSkills.getEntry(i);
        }

        return  "------------------------------------------------------------------"
                + "\nJob ID: " + jobId
                + "\nTitle: " + title
                + "\nCompany: " + company
                + "\nLocation: " + location
                + "\nJob Type: " + jobType
                + String.format("\nSalary Range: RM %.2f - RM %.2f", minSalary, maxSalary)
                + "\nRequired Experience: " + requiredExperience
                + "\nRequired Skills: " + skillList
                + "\n------------------------------------------------------------------\n";
    }

    @Override
    public int compareTo(Job other) {
        return Integer.compare(this.jobId, other.jobId); // Example comparison based on title (case-insensitive)
    }

    // Useful for sorting/filtering by average salary
    public double getAverageSalary() {
        return (minSalary + maxSalary) / 2.0;
    }

    // Getter
    public int getId() {
        return jobId;
    }

    public String getTitle() {
        return title;
    }

    public String getCompany() {
        return company;
    }

    public String getLocation() {
        return location;
    }

    public String getJobType() {
        return jobType;
    }

    public double getMinSalary() {
        return minSalary;
    }

    public double getMaxSalary() {
        return maxSalary;
    }

    public int getRequiredExperience() {
        return requiredExperience;
    }

    public DoublyLinkedList<Skills> getRequiredSkills() {
        return requiredSkills;
    }

    // Setter

    public void setId(int jobId) {
        this.jobId = jobId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setJobType(String jobType) {
        this.jobType = jobType;
    }

    public void setMinSalary(double minSalary) {
        this.minSalary = minSalary;
    }

    public void setMaxSalary(double maxSalary) {
        this.maxSalary = maxSalary;
    }

    public void setRequiredExperience(int requiredExperience) {
        this.requiredExperience = requiredExperience;
    }

    // cloning the existing data
    public static DoublyLinkedList<Skills> addSkills(DoublyLinkedList<Skills> skillData) {
        DoublyLinkedList<Skills> skillDataList = new DoublyLinkedList<>();

        for (int i = 0; i < skillData.getNumberOfEntries(); i++) {
            Skills data = skillData.getEntry(i);
            skillDataList.add(new Skills(data.getName(), data.getProficiency(), data.getImportance()));
        }

        return skillDataList;
    }

    public static DoublyLinkedList<Skills> generateSkills(Skills... skills) {
        DoublyLinkedList<Skills> list = new DoublyLinkedList<>();
        for (Skills s : skills) {
            list.add(s);
        }
        return list;
    }

    // Static method to update lastJobId
    public static void updateLastJobId(int id) {
        if (id >= lastJobId) {
            lastJobId = id + 1;
        }
    }

}
