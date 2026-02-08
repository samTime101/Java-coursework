package coursework_final_2;

import java.util.Arrays;

/**
 * Represents a single competitor in the competition.
 * Stores personal details, level, and an array of scores.
 * Includes methods to calculate overall score based on specific rules.
 * @author Samip Regmi
 * @version 1.0
 */
public class SAMCompetitor {
    private int competitorID;
    private Name name;
    private String level;
    private int age;
    private int[] scores;

    /**
     * Constructs a new SAMCompetitor.
     * @param competitorID Unique ID for the competitor.
     * @param name Name object containing first and last name.
     * @param level The competition level (Beginner, Intermediate, Advanced).
     * @param age Age of the competitor.
     * @param scores Array of 5 integer scores.
     */
    public SAMCompetitor(int competitorID, Name name, String level, int age, int[] scores) {
        this.competitorID = competitorID;
        this.name = name;
        this.level = level;
        this.age = age;
        this.scores = scores;
    }

    /**
     * Gets the competitor's unique ID.
     * @return The competitor ID.
     */
    public int getCompetitorID() { 
        return competitorID;
    }
    
    /**
     * Gets the competitor's name object.
     * @return The Name object.
     */
    public Name getName() {
        return name;
    }
    
    /**
     * Gets the competitor's level.
     * @return The level as a String.
     */
    public String getLevel() { 
        return level;
    }
    
    /**
     * Gets the competitor's age.
     * @return The age.
     */
    public int getAge() { 
        return age;
    }
    
    /**
     * Gets the array of scores.
     * @return Integer array of scores.
     */
    public int[] getScoreArray() { 
        return scores;
    }

    /**
     * Calculates the overall score by disregarding the highest and lowest scores
     * and averaging the remaining ones.
     * @return The calculated overall score as a double.
     */
    public double getOverallScore() {
        if (scores == null || scores.length < 3) {
            return 0.0;
        }

        int total = 0;
        int min = scores[0];
        int max = scores[0];

        for (int s : scores) {
            total += s;
            if (s < min) min = s;
            if (s > max) max = s;
        }

        total = total - min - max;
        return (double) total / (scores.length - 2);
    }

    /**
     * Returns full details of the competitor in a readable format.
     * @return String containing all details.
     */
    public String getFullDetails() {
        return "SAMCompetitor number " + competitorID + ", name " + name.getFullName() + ".\n" +
               name.getFirstName() + " is a " + level + " aged " + age + 
               " and received these scores: " + Arrays.toString(scores) + ".\n" +
               "This gives an overall score of " + String.format("%.1f", getOverallScore()) + ".";
    }

    /**
     * Returns short details including ID, initials, and overall score.
     * @return String containing short details.
     */
    public String getShortDetails() {
        String initials = "" + name.getFirstName().charAt(0) + name.getLastName().charAt(0);
        return "CN " + competitorID + " (" + initials + ") has overall score " + String.format("%.1f", getOverallScore()) + ".";
    }
}