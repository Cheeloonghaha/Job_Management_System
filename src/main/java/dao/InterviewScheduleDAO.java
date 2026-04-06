package dao;

import adt.DoublyLinkedList;
import adt.DoublyLinkedInterface;
import entity.InterviewSchedule;
import java.io.*;
import java.time.LocalDateTime;

public class InterviewScheduleDAO {
    private static final String FILE_NAME = "interviews.dat";
    private DoublyLinkedInterface<InterviewSchedule> interviewList;

    public InterviewScheduleDAO() {
        this.interviewList = new DoublyLinkedList<>();
        
        // Try to load existing data
        DoublyLinkedInterface<InterviewSchedule> loadedList = retrieveFromFile();
        
        // If no data exists or list is empty, initialize with sample data
        if (loadedList == null || loadedList.getNumberOfEntries() == 0) {
            initializeSampleData();
        } else {
            this.interviewList = loadedList;
        }
    }

    private void initializeSampleData() {
        // Create base date time for sample data
        LocalDateTime baseDate = LocalDateTime.of(2024, 4, 25, 10, 30);
        
        // Sample interviews with varied statuses, scores, and dates
        InterviewSchedule[] interviews = {
            // Day 1 - April 25
            new InterviewSchedule(1, 2001, 1001, baseDate, "Meeting Room A", 
                "COMPLETED", 92.5, "Excellent technical skills", 95, "Strong problem-solving abilities"),
            
            new InterviewSchedule(2, 2002, 1001, baseDate.plusMinutes(30), "Meeting Room B", 
                "SUCCESSFUL", 88.0, "Great communication", 85, "Good team player"),
            
            new InterviewSchedule(3, 2003, 1002, baseDate.plusMinutes(60), "Meeting Room C", 
                "UNSUCCESSFUL", 65.5, "Limited technical knowledge", 60, "Needs improvement in core concepts"),
            
            // Day 2 - April 26
            new InterviewSchedule(4, 2004, 1003, baseDate.plusDays(1), "Meeting Room A", 
                "COMPLETED", 78.5, "Good analytical skills", 75, "Shows potential"),
            
            new InterviewSchedule(5, 2005, 1002, baseDate.plusDays(1).plusMinutes(30), "Meeting Room B", 
                "SUCCESSFUL", 94.0, "Outstanding performance", 96, "Perfect fit for the role"),
            
            new InterviewSchedule(6, 2006, 1004, baseDate.plusDays(1).plusMinutes(60), "Meeting Room C", 
                "PENDING", 85.0, "", 0, ""),
            
            // Day 3 - April 27
            new InterviewSchedule(7, 2007, 1003, baseDate.plusDays(2), "Meeting Room A", 
                "COMPLETED", 82.5, "Good technical foundation", 80, "Needs mentoring"),
            
            new InterviewSchedule(8, 2008, 1005, baseDate.plusDays(2).plusMinutes(30), "Meeting Room B", 
                "SUCCESSFUL", 91.0, "Excellent leadership skills", 93, "Great cultural fit"),
            
            new InterviewSchedule(9, 2009, 1004, baseDate.plusDays(2).plusMinutes(60), "Meeting Room C", 
                "UNSUCCESSFUL", 68.0, "Communication needs improvement", 65, "Language barrier issues"),
            
            // Day 4 - April 28
            new InterviewSchedule(10, 2010, 1005, baseDate.plusDays(3), "Meeting Room A", 
                "COMPLETED", 86.5, "Strong technical background", 88, "Good problem-solving approach"),
            
            new InterviewSchedule(11, 2011, 1006, baseDate.plusDays(3).plusMinutes(30), "Meeting Room B", 
                "PENDING", 89.0, "", 0, ""),
            
            new InterviewSchedule(12, 2012, 1006, baseDate.plusDays(3).plusMinutes(60), "Meeting Room C", 
                "SUCCESSFUL", 95.5, "Outstanding technical expertise", 97, "Exceptional candidate"),
            
            // Day 5 - April 29
            new InterviewSchedule(13, 2013, 1007, baseDate.plusDays(4), "Meeting Room A", 
                "COMPLETED", 77.0, "Average performance", 75, "Needs more experience"),
            
            new InterviewSchedule(14, 2014, 1007, baseDate.plusDays(4).plusMinutes(30), "Meeting Room B", 
                "UNSUCCESSFUL", 62.5, "Below expectations", 58, "Skills don't match requirements"),
            
            new InterviewSchedule(15, 2015, 1008, baseDate.plusDays(4).plusMinutes(60), "Meeting Room C", 
                "SUCCESSFUL", 93.0, "Excellent all-round performance", 94, "Strong leadership potential")
        };

        // Add all interviews to the list
        for (InterviewSchedule interview : interviews) {
            interviewList.add(interview);
        }
        
        // Save to file
        saveToFile(interviewList);
    }

    // Create
    public boolean add(InterviewSchedule interview) {
        // Find the highest existing ID
        int maxId = 0;
        for (int i = 0; i < interviewList.getNumberOfEntries(); i++) {
            InterviewSchedule existing = interviewList.getEntry(i);
            if (existing != null && existing.getId() > maxId) {
                maxId = existing.getId();
            }
        }
        
        // Always set the new ID as maxId + 1
        interview.setId(maxId + 1);
        
        boolean success = interviewList.add(interview);
        if (success) {
            interviewList.sort();  // Ensure list stays sorted
            saveToFile(interviewList);
        }
        return success;
    }

    // Read
    public InterviewSchedule getById(int id) {
        int index = interviewList.binarySearch(id);
        return index != -1 ? interviewList.getEntry(index) : null;
    }

    public DoublyLinkedInterface<InterviewSchedule> getAll() {
        return interviewList;
    }

    // Update
    public boolean update(InterviewSchedule interview) {
        boolean success = interviewList.update(interview);
        if (success) {
            interviewList.sort();  // Ensure list stays sorted
            saveToFile(interviewList);
        }
        return success;
    }

    // Delete
    public boolean delete(int id) {
        boolean success = interviewList.remove(id);
        if (success) {
            interviewList.sort();  // Ensure list stays sorted
            saveToFile(interviewList);
        }
        return success;
    }

    // File Operations
    public DoublyLinkedInterface<InterviewSchedule> retrieveFromFile() {
        DoublyLinkedInterface<InterviewSchedule> list = new DoublyLinkedList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return list;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            list = (DoublyLinkedInterface<InterviewSchedule>) ois.readObject();
            list.sort();  // Ensure list is sorted after loading
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error reading from file: " + e.getMessage());
        }
        return list;
    }

    public void saveToFile(DoublyLinkedInterface<InterviewSchedule> interviews) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            interviews.sort();  // Ensure list is sorted before saving
            oos.writeObject(interviews);
        } catch (IOException e) {
            System.err.println("Error saving to file: " + e.getMessage());
        }
    }

    // Method to reset data (for testing/initialization)
    public void resetData() {
        // Delete the existing file
        File file = new File(FILE_NAME);
        if (file.exists()) {
            file.delete();
        }
        
        // Create new list and initialize with sample data
        interviewList = new DoublyLinkedList<>();
        initializeSampleData();
    }
} 