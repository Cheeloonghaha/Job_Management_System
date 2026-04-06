package dao;

import adt.DoublyLinkedList;
import adt.DoublyLinkedInterface;
import entity.InterviewSchedule;
import java.time.LocalDateTime;
import java.io.File;

public class InterviewSchedule_Initializer {
    private InterviewScheduleDAO dao;

    public InterviewSchedule_Initializer() {
        dao = new InterviewScheduleDAO();
        // Force delete the existing file
        File file = new File("interviews.dat");
        if (file.exists()) {
            file.delete();
        }
        // Create new DAO to force initialization
        dao = new InterviewScheduleDAO();
        System.out.println("Interview data has been initialized with 15 sample interviews!");
    }

    public static void main(String[] args) {
        new InterviewSchedule_Initializer();
    }
} 