/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author bosco
 */

public class ApplicantRanking implements Comparable<ApplicantRanking> {
    private int applicantId;
    private String applicantName;
    private int score;
    private String feedback;
    
    public ApplicantRanking(int applicantId, String applicantName, int score, String feedback) {
        this.applicantId = applicantId;
        this.applicantName = applicantName;
        this.score = score;
        this.feedback = feedback;
    }
    
    // Comparable implementation to sort by score in descending order
    @Override
    public int compareTo(ApplicantRanking other) {
        return Integer.compare(other.score, this.score); // Descending order
    }
    
    // Getters
    public int getApplicantId() { return applicantId; }
    public String getApplicantName() { return applicantName; }
    public int getScore() { return score; }
    public String getFeedback() { return feedback; }
    
    @Override
    public String toString() {
        return String.format("Applicant ID: %d, Name: %s, Score: %d, Feedback: %s", 
                applicantId, applicantName, score, feedback);
    }
}