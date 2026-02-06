package coursework;

/**
 * Represents a person's name with first and last name components.
 * Provides functionality to retrieve name details and initials.
 */
public class Name {

    private String firstName;
    private String lastName;

    /**
     * Constructs a new Name object.
     *
     * @param firstName The first name.
     * @param lastName  The last name.
     */
    public Name(String firstName, String lastName) {
        this.firstName = firstName == null ? "" : firstName;
        this.lastName = lastName == null ? "" : lastName;
    }

    /**
     * Gets the first name.
     *
     * @return The first name.
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Gets the last name.
     *
     * @return The last name.
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Generates the initials from the first and last name.
     * If a name part is empty, it uses '?' as a placeholder.
     *
     * @return A string containing the initials.
     */
    public String getInitials() {
        char f = firstName.isEmpty() ? '?' : firstName.charAt(0);
        char l = lastName.isEmpty() ? '?' : lastName.charAt(0);
        return "" + f + l;
    }

    /**
     * Returns the full name (First Last).
     *
     * @return The full name, trimmed of extra whitespace.
     */
    public String getFullName() {
        return (firstName + " " + lastName).trim();
    }
}
