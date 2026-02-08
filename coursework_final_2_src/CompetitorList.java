package coursework_final_2;

import java.util.ArrayList;

/**
 * Manages the collection of SAMCompetitor objects.
 * Handles loading data from the database, adding new competitors,
 * and generating statistical reports including top performer and score frequency.
 * @author Samip Regmi
 * @version 1.0
 */
public class CompetitorList {
    private ArrayList<SAMCompetitor> samCompetitors;

    /**
     * Constructor initializes the list by loading existing data from the database.
     */
    public CompetitorList() {
        this.samCompetitors = Manager.loadCompetitors();
    }
    
    /**
     * Adds a new competitor to the list and saves it to the database.
     * @param c The SAMCompetitor object to add.
     */
    public void addCompetitor(SAMCompetitor c) {
        samCompetitors.add(c);
        Manager.saveCompetitor(c);
    }

    /**
     * Retrieves the list of all competitors.
     * @return ArrayList of SAMCompetitor objects.
     */
    public ArrayList<SAMCompetitor> getAllCompetitors() {
        return samCompetitors;
    }

    /**
     * Identifies the competitor with the highest overall score.
     * @return The SAMCompetitor object with the highest score, or null if list is empty.
     */
    public SAMCompetitor getTopPerformer() {
        if (samCompetitors.isEmpty()) return null;
        SAMCompetitor top = samCompetitors.get(0);
        for (SAMCompetitor c : samCompetitors) {
            if (c.getOverallScore() > top.getOverallScore()) {
                top = c;
            }
        }
        return top;
    }

    /**
     * Generates a comprehensive statistical report.
     * Includes the Top Performer and the Frequency of individual scores (0-5).
     * @return A formatted String containing the report.
     */
    public String generateReport() {
        StringBuilder report = new StringBuilder();
        
        SAMCompetitor top = getTopPerformer();
        if (top != null) {
            report.append("TOP PERFORMER:\n");
            report.append("ID: " + top.getCompetitorID() + " ");
            report.append(top.getName().getFullName() + " with score " + 
                          String.format("%.1f", top.getOverallScore()) + "\n");
        } else {
            report.append("No competitors found.\n");
        }

        report.append("\nFREQUENCY OF INDIVIDUAL SCORES:\n");
        report.append(String.format("%-10s %-10s\n", "Score", "Frequency"));
        report.append("--------------------\n");
        
        int[] freq = new int[6];
        for (SAMCompetitor c : samCompetitors) {
            for (int s : c.getScoreArray()) {
                if(s >= 0 && s <= 5) freq[s]++;
            }
        }
        
        for (int i=0; i<=5; i++) {
            report.append(String.format("%-10d %-10d\n", i, freq[i]));
        }
        
        return report.toString();
    }
    
    /**
     * Searches for a competitor by their unique ID.
     * @param id The competitor ID to search for.
     * @return The SAMCompetitor object if found, otherwise null.
     */
    public SAMCompetitor findById(int id) {
        for(SAMCompetitor c : samCompetitors) {
            if(c.getCompetitorID() == id) return c;
        }
        return null;
    }
}