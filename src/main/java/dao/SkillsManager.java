package dao;

import adt.DoublyLinkedList;
import entity.Skills;
import java.io.*;

public class SkillsManager {
      private static final String FILE_NAME = "skills.dat";
      private static SkillsManager instance;
      private DoublyLinkedList<Skills> skillsList;

      private SkillsManager() {
            loadSkills();
            if (skillsList.getNumberOfEntries() == 0) {
                  initializeDefaultSkills();
                  saveSkills();
            }
      }

      public static SkillsManager getInstance() {
            if (instance == null) {
                  instance = new SkillsManager();
            }
            return instance;
      }

      //Retrieve skills from file
      private void loadSkills() {
            skillsList = new DoublyLinkedList<>();
            File file = new File(FILE_NAME);
            if (!file.exists()) {
                  return;
            }
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                  skillsList = (DoublyLinkedList<Skills>) ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                  e.printStackTrace();
            }
      }

      //Ssave to file 
      private void saveSkills() {
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
                  oos.writeObject(skillsList);
            } catch (IOException e) {
                  e.printStackTrace();
            }
      }

      private void initializeDefaultSkills() {
            // Programming Languages
            addSkill("Java");
            addSkill("Python");
            addSkill("JavaScript");
            addSkill("C++");
            addSkill("SQL");

            // Web Development 
            addSkill("HTML/CSS");
            addSkill("React");
            addSkill("Node.js");
            addSkill("RESTful APIs");
            addSkill("Database Design");

            // Data Science
            addSkill("Machine Learning");
            addSkill("Statistics");
            addSkill("Data Analysis");
            addSkill("R Programming");

            // DevOps
            addSkill("Docker");
            addSkill("CI/CD");
            addSkill("Cloud Platforms");

            // Design
            addSkill("Figma");
            addSkill("User Research");
            addSkill("Wireframing");
            addSkill("UI/UX Design");

            // Project Management
            addSkill("Project Planning");
            addSkill("Agile Methodologies");
            addSkill("Team Leadership");
            addSkill("Risk Management");

            // Network & Security
            addSkill("Network Security");
            addSkill("Cisco Technologies");
            addSkill("Troubleshooting");
            addSkill("Penetration Testing");

            // Mobile Development
            addSkill("Android Development");
            addSkill("iOS Development");
            addSkill("Mobile UI Design");
            addSkill("Cross-platform Development");

            // Testing
            addSkill("Test Automation");
            addSkill("Manual Testing");
            addSkill("Bug Tracking");
            addSkill("Performance Testing");

            // Soft Skills
            addSkill("Communication");
            addSkill("Problem Solving");
            addSkill("Time Management");
            addSkill("Teamwork");
            addSkill("Conflict Resolution");
      }

      public void addSkill(String name) {
            // Check if skill already exists
            if (!hasSkill(name)) {
                  skillsList.add(new Skills(name));
                  saveSkills();
            }
      }

      public boolean hasSkill(String name) {
            for (int i = 0; i < skillsList.getNumberOfEntries(); i++) {
                  if (skillsList.getEntry(i).getName().equalsIgnoreCase(name)) {
                        return true;
                  }
            }
            return false;
      }

      public Skills getSkill(String name) {
            for (int i = 0; i < skillsList.getNumberOfEntries(); i++) {
                  Skills skill = skillsList.getEntry(i);
                  if (skill.getName().equalsIgnoreCase(name)) {
                        return skill;
                  }
            }
            return null;
      }

      public DoublyLinkedList<Skills> getAllSkills() {
            return skillsList;
      }

      public String[] getSkillNames() {
            String[] names = new String[skillsList.getNumberOfEntries()];
            for (int i = 0; i < skillsList.getNumberOfEntries(); i++) {
                  names[i] = skillsList.getEntry(i).getName();
            }
            return names;
      }
}