package dao;

import adt.DoublyLinkedList;
import entity.Applicant;
import java.io.*;
import adt.DoublyLinkedInterface;

public class ApplicantDao {
    private static final String FILE_NAME = "applicants.dat";
    private DoublyLinkedInterface<Applicant> applicantList;

    public ApplicantDao() {
        this.applicantList = retrieveFromFile();
    }

    public DoublyLinkedInterface<Applicant> retrieveFromFile() {
        DoublyLinkedInterface<Applicant> applicantList = new DoublyLinkedList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return applicantList;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            applicantList = (DoublyLinkedInterface<Applicant>) ois.readObject();
            // Update lastApplicantId based on loaded applicants
            for (int i = 0; i < applicantList.getNumberOfEntries(); i++) {
                Applicant.updateLastApplicantId(applicantList.getEntry(i).getId());
            }
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return applicantList;
    }

    public void saveToFile(DoublyLinkedInterface<Applicant> applicantList) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(applicantList);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}