package entity;

import java.io.Serializable;
import adt.DoublyLinkedList;
import adt.DoublyLinkedInterface;
import java.time.LocalDateTime;

public class InterviewSchedule implements Serializable, Comparable<InterviewSchedule> {
    private static final long serialVersionUID = 1L;
    private int id;
    private int applicantId;
    private int jobId;
    private LocalDateTime interviewDateTime;
    private String location;
    private String status;
    private double matchScore;
    private String notes;
    private int performanceScore;
    private String feedback;
    private DoublyLinkedInterface<FeedbackRating> feedbackRatings;
    private String interviewerNotes;
    private String recommendations;
    private double overallScore; // Weighted score combining all factors

    // Inner class to store feedback ratings
    private static class FeedbackRating implements Comparable<FeedbackRating> {
        private String category;
        private int rating;

        public FeedbackRating(String category, int rating) {
            this.category = category;
            this.rating = rating;
        }

        public String getCategory() { return category; }
        public int getRating() { return rating; }

        @Override
        public int compareTo(FeedbackRating other) {
            return this.category.compareTo(other.category);
        }
    }

    public InterviewSchedule(int id, int applicantId, int jobId, LocalDateTime interviewDateTime, 
                           String location, String status, double matchScore, String notes,
                           int performanceScore, String feedback) {
        this.id = id;
        this.applicantId = applicantId;
        this.jobId = jobId;
        this.interviewDateTime = interviewDateTime;
        this.location = location;
        this.status = status;
        this.matchScore = matchScore;
        this.notes = notes;
        this.performanceScore = performanceScore;
        this.feedback = feedback;
        this.feedbackRatings = new DoublyLinkedList<>();
        this.interviewerNotes = "";
        this.recommendations = "";
        calculateOverallScore();
    }

    private void calculateOverallScore() {
        // Weighted scoring system
        double matchWeight = 0.3;
        double performanceWeight = 0.4;
        double feedbackWeight = 0.3;
        
        // Calculate average feedback score
        double totalRating = 0;
        int count = 0;
        for (int i = 0; i < feedbackRatings.getNumberOfEntries(); i++) {
            totalRating += feedbackRatings.getEntry(i).getRating();
            count++;
        }
        double feedbackScore = count > 0 ? totalRating / count : 0;
        
        this.overallScore = (matchScore * matchWeight) + 
                           (performanceScore * performanceWeight) + 
                           (feedbackScore * feedbackWeight);
    }

    public void addFeedbackRating(String category, int rating) {
        feedbackRatings.add(new FeedbackRating(category, rating));
        calculateOverallScore();
    }

    public double getOverallScore() {
        return overallScore;
    }

    public void setInterviewerNotes(String notes) {
        this.interviewerNotes = notes;
    }

    public void setRecommendations(String recommendations) {
        this.recommendations = recommendations;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getApplicantId() {
        return applicantId;
    }

    public void setApplicantId(int applicantId) {
        this.applicantId = applicantId;
    }

    public int getJobId() {
        return jobId;
    }

    public void setJobId(int jobId) {
        this.jobId = jobId;
    }

    public LocalDateTime getInterviewDateTime() {
        return interviewDateTime;
    }

    public void setInterviewDateTime(LocalDateTime interviewDateTime) {
        this.interviewDateTime = interviewDateTime;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getMatchScore() {
        return matchScore;
    }

    public void setMatchScore(double matchScore) {
        this.matchScore = matchScore;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public int getPerformanceScore() {
        return performanceScore;
    }

    public void setPerformanceScore(int performanceScore) {
        if (performanceScore >= 0 && performanceScore <= 100) {
            this.performanceScore = performanceScore;
        }
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    @Override
    public int compareTo(InterviewSchedule other) {
        // Compare by performance score in descending order
        return Integer.compare(other.performanceScore, this.performanceScore);
    }

    // New method for date-based comparison
    public int compareByDateTime(InterviewSchedule other) {
        // First compare by date and time
        int dateTimeCompare = this.interviewDateTime.compareTo(other.interviewDateTime);
        if (dateTimeCompare != 0) {
            return dateTimeCompare;
        }
        
        // If same date and time, compare by ID
        return Integer.compare(this.id, other.id);
    }

    @Override
    public String toString() {
        StringBuilder feedbackRatingsStr = new StringBuilder();
        for (int i = 0; i < feedbackRatings.getNumberOfEntries(); i++) {
            FeedbackRating rating = feedbackRatings.getEntry(i);
            feedbackRatingsStr.append(rating.getCategory())
                             .append(": ")
                             .append(rating.getRating())
                             .append(", ");
        }
        
        return String.format("Interview Schedule ID: %d\n" +
                           "Applicant ID: %d\n" +
                           "Job ID: %d\n" +
                           "Date & Time: %s\n" +
                           "Location: %s\n" +
                           "Status: %s\n" +
                           "Match Score: %.2f\n" +
                           "Performance Score: %d\n" +
                           "Overall Score: %.2f\n" +
                           "Feedback: %s\n" +
                           "Feedback Ratings: %s\n" +
                           "Interviewer Notes: %s\n" +
                           "Recommendations: %s\n" +
                           "Notes: %s\n",
                           id, applicantId, jobId, interviewDateTime, location, status, 
                           matchScore, performanceScore, overallScore, feedback, 
                           feedbackRatingsStr.toString(),
                           interviewerNotes, recommendations, notes);
    }
} 