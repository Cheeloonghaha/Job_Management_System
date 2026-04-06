package dao;

import java.io.*;
import adt.DoublyLinkedList;
import entity.Job;
import adt.DoublyLinkedInterface;

public class JobDao {
    private static final String FILE_NAME = "jobs.dat";
    private DoublyLinkedInterface<Job> jobDaoList;

    public JobDao() {
        this.jobDaoList = retrieveFromFile();
    }
    
    public DoublyLinkedInterface<Job> retrieveFromFile() {
        this.jobDaoList = new DoublyLinkedList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return jobDaoList;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            jobDaoList = (DoublyLinkedInterface<Job>) ois.readObject();
            // Update lastJobId based on loaded jobs
            for (int i = 0; i < jobDaoList.getNumberOfEntries(); i++) {
                Job.updateLastJobId(jobDaoList.getEntry(i).getId());
            }
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return jobDaoList;
    }

    public void saveToFile(DoublyLinkedInterface<Job> jobList) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(jobList);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
