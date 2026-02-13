/**
 * Represents a guest at the North Shore Hotel.
 * Each guest has a name, contact information,
 * and a unique guest ID.
 *
 * @author North Shore Hotel
 * @version 1.0
 */
public class Guest {

    /** The full name of the guest. */
    private String name;

    /** The email address of the guest. */
    private String email;

    /** The phone number of the guest. */
    private String phone;

    /** The unique guest ID. */
    private int guestId;

    /**
     * Default constructor. Creates a guest with
     * default placeholder values.
     */
    public Guest() {
        this.name = "Unknown";
        this.email = "unknown@email.com";
        this.phone = "000-000-0000";
        this.guestId = 0;
    }

    /**
     * Parameterized constructor for creating a guest
     * with specific details.
     *
     * @param name    the full name of the guest
     * @param email   the email address
     * @param phone   the phone number
     * @param guestId the unique guest ID
     */
    public Guest(String name, String email,
                 String phone, int guestId) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.guestId = guestId;
    }

    /**
     * Gets the name of the guest.
     *
     * @return the guest name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the guest.
     *
     * @param name the guest name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the email of the guest.
     *
     * @return the email address
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the email of the guest.
     *
     * @param email the email to set
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Gets the phone number of the guest.
     *
     * @return the phone number
     */
    public String getPhone() {
        return phone;
    }

    /**
     * Sets the phone number of the guest.
     *
     * @param phone the phone number to set
     */
    public void setPhone(String phone) {
        this.phone = phone;
    }

    /**
     * Gets the guest ID.
     *
     * @return the guest ID
     */
    public int getGuestId() {
        return guestId;
    }

    /**
     * Sets the guest ID.
     *
     * @param guestId the guest ID to set
     */
    public void setGuestId(int guestId) {
        this.guestId = guestId;
    }

    /**
     * Returns a string representation of the guest.
     *
     * @return formatted string with guest details
     */
    @Override
    public String toString() {
        return "Guest #" + guestId + ": " + name
            + " | " + email + " | " + phone;
    }
}
