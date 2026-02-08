package coursework_final_2;

/**
 * A simple utility class to store and retrieve First and Last names.
 * @author Samip Regmi
 * @version 1.0
 */
public class Name {
    private String firstName;
    private String lastName;

    /**
     * Constructs a Name object.
     * @param firstName The first name.
     * @param lastName The last name.
     */
    public Name(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    /**
     * Gets the first name.
     * @return First name string.
     */
    public String getFirstName() { 
        return firstName;
    }
    
    /**
     * Gets the last name.
     * @return Last name string.
     */
    public String getLastName() { 
        return lastName;
    }
    
    /**
     * Gets the full name (First + Space + Last).
     * @return Full name string.
     */
    public String getFullName() { 
        return firstName + " " + lastName;
    }
}