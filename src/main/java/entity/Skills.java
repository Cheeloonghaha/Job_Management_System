/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import java.io.Serializable;

/**
 *
 * @author HP
 */
public class Skills implements Comparable<Skills>, Serializable {
    private String name;
    private int proficiency; // Normalized scale: 1-5 (1: Beginner, 2: Intermediate, 3: Advanced, 4: Expert,
                             // 5: Master)
    private int importance; // Normalized scale: 1-3 (1: Nice to have, 2: Important, 3: Critical)
    private String category;
    private static final long serialVersionUID = 1L;

    // Skill categories for better matching
    public static final String[] CATEGORIES = {
            "Programming",
            "Data Science",
            "Web Development",
            "DevOps",
            "Design",
            "Project Management",
            "Network & Security",
            "Testing"
    };

    // constructors
    public Skills(String name) {
        this.name = name;
    }

    public Skills(String name, int proficiency, int importance) {
        this.name = name;
        setProficiency(proficiency);
        setImportance(importance);
        this.category = determineCategory(name);
    }

    // determine skill category based on skill name
    private String determineCategory(String skillName) {
        skillName = skillName.toLowerCase();

        // Programming languages and related
        if (skillName.contains("java") || skillName.contains("python") ||
                skillName.contains("javascript") || skillName.contains("sql")) {
            return "Programming";
        }

        // Data Science
        if (skillName.contains("machine learning") || skillName.contains("statistics") ||
                skillName.contains("data analysis") || skillName.contains("deep learning")) {
            return "Data Science";
        }

        // Web Development
        if (skillName.contains("react") || skillName.contains("node.js") ||
                skillName.contains("html") || skillName.contains("css") ||
                skillName.contains("api")) {
            return "Web Development";
        }

        // DevOps
        if (skillName.contains("docker") || skillName.contains("ci/cd") ||
                skillName.contains("cloud")) {
            return "DevOps";
        }

        // Design
        if (skillName.contains("design") || skillName.contains("figma") ||
                skillName.contains("ui") || skillName.contains("ux")) {
            return "Design";
        }

        // Project Management
        if (skillName.contains("project") || skillName.contains("agile") ||
                skillName.contains("leadership")) {
            return "Project Management";
        }

        // Network & Security
        if (skillName.contains("network") || skillName.contains("security") ||
                skillName.contains("cisco")) {
            return "Network & Security";
        }

        // Testing
        if (skillName.contains("test") || skillName.contains("bug")) {
            return "Testing";
        }

        return "Other";
    }

    //For JobManagement
    @Override
    public String toString() {
        return String.format("\n  %-25s (Proficiency: %2d/5, Importance: %d/3)", name, proficiency, importance);
    }
    //For Applicant
    public String toStringSimple() {
        return String.format("\n  %-25s (Proficiency: %2d/5)", name, proficiency);
    }

    @Override
    public int compareTo(Skills other) {
        // First compare by importance
        if (this.importance != other.importance) {
            return Integer.compare(other.importance, this.importance); // Descending
        }
        // Then compare by proficiency
        return Integer.compare(other.proficiency, this.proficiency); // Descending
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public int getProficiency() {
        return proficiency;
    }

    public int getImportance() {
        return importance;
    }

    public String getCategory() {
        return category;
    }

    private void setProficiency(int level) {
        
        this.proficiency = level;
    }

    private void setImportance(int level) {

        this.importance = level;
    }


    // Calculate similarity score between two skills (0.0 to 1.0)
    public double calculateSimilarity(Skills other) {
        // Exact match
        if (this.name.equalsIgnoreCase(other.name)) {
            return 1.0;
        }
        // Same category - partial match
        if (this.category.equals(other.category)) {
            return 0.5; // 50% similarity for same category
        }
        // Different categories
        return 0.0;
    }
}
