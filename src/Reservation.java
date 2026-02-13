import java.util.ArrayList;

/**
 * Represents a reservation at the North Shore Hotel.
 * A reservation links a guest to a room for a
 * specified number of nights and tracks all amenities,
 * dining charges, cleaning fees, and maintenance
 * requests incurred during the stay.
 *
 * @author North Shore Hotel
 * @version 1.0
 */
public class Reservation {

    /** The guest who made the reservation. */
    private Guest guest;

    /** The room reserved. */
    private Room room;

    /** The number of nights for the stay. */
    private int nights;

    /** The check-in date as a string. */
    private String checkInDate;

    /** The check-out date as a string. */
    private String checkOutDate;

    /** Whether the guest has checked in. */
    private boolean checkedIn;

    /** Whether the guest has checked out. */
    private boolean checkedOut;

    /** List of amenities used during the stay. */
    private ArrayList<Amenity> amenitiesUsed;

    /**
     * Default constructor. Creates an empty
     * reservation with default values.
     */
    public Reservation() {
        this.guest = new Guest();
        this.room = new Room();
        this.nights = 0;
        this.checkInDate = "N/A";
        this.checkOutDate = "N/A";
        this.checkedIn = false;
        this.checkedOut = false;
        this.amenitiesUsed = new ArrayList<>();
    }

    /**
     * Parameterized constructor for creating a
     * reservation with specific details.
     *
     * @param guest        the guest making the
     *                     reservation
     * @param room         the room being reserved
     * @param nights       the number of nights
     * @param checkInDate  the check-in date
     * @param checkOutDate the check-out date
     */
    public Reservation(Guest guest, Room room,
                       int nights,
                       String checkInDate,
                       String checkOutDate) {
        this.guest = guest;
        this.room = room;
        this.nights = nights;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.checkedIn = false;
        this.checkedOut = false;
        this.amenitiesUsed = new ArrayList<>();
    }

    /**
     * Checks the guest into the hotel. Marks the
     * room as occupied.
     */
    public void checkIn() {
        this.checkedIn = true;
        this.room.setAvailable(false);
    }

    /**
     * Checks the guest out of the hotel. Marks the
     * room as available again.
     */
    public void checkOut() {
        this.checkedOut = true;
        this.room.setAvailable(true);
    }

    /**
     * Adds an amenity to this reservation.
     *
     * @param amenity the amenity to add
     */
    public void addAmenity(Amenity amenity) {
        amenitiesUsed.add(amenity);
    }

    /**
     * Calculates the total cost of the stay
     * including room charges and all amenities.
     *
     * @return the total cost in dollars
     */
    public double calculateTotal() {
        double total = room.getNightlyRate() * nights;
        for (Amenity a : amenitiesUsed) {
            total += a.getCost();
        }
        return total;
    }

    /**
     * Gets the guest.
     *
     * @return the guest
     */
    public Guest getGuest() {
        return guest;
    }

    /**
     * Sets the guest.
     *
     * @param guest the guest to set
     */
    public void setGuest(Guest guest) {
        this.guest = guest;
    }

    /**
     * Gets the room.
     *
     * @return the room
     */
    public Room getRoom() {
        return room;
    }

    /**
     * Sets the room.
     *
     * @param room the room to set
     */
    public void setRoom(Room room) {
        this.room = room;
    }

    /**
     * Gets the number of nights.
     *
     * @return the number of nights
     */
    public int getNights() {
        return nights;
    }

    /**
     * Sets the number of nights.
     *
     * @param nights the number of nights to set
     */
    public void setNights(int nights) {
        this.nights = nights;
    }

    /**
     * Gets the check-in date.
     *
     * @return the check-in date
     */
    public String getCheckInDate() {
        return checkInDate;
    }

    /**
     * Sets the check-in date.
     *
     * @param checkInDate the check-in date to set
     */
    public void setCheckInDate(String checkInDate) {
        this.checkInDate = checkInDate;
    }

    /**
     * Gets the check-out date.
     *
     * @return the check-out date
     */
    public String getCheckOutDate() {
        return checkOutDate;
    }

    /**
     * Sets the check-out date.
     *
     * @param checkOutDate the check-out date to set
     */
    public void setCheckOutDate(
        String checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    /**
     * Checks if the guest has checked in.
     *
     * @return true if checked in
     */
    public boolean isCheckedIn() {
        return checkedIn;
    }

    /**
     * Sets the checked-in status.
     *
     * @param checkedIn the checked-in status to set
     */
    public void setCheckedIn(boolean checkedIn) {
        this.checkedIn = checkedIn;
    }

    /**
     * Checks if the guest has checked out.
     *
     * @return true if checked out
     */
    public boolean isCheckedOut() {
        return checkedOut;
    }

    /**
     * Sets the checked-out status.
     *
     * @param checkedOut the checked-out status
     */
    public void setCheckedOut(boolean checkedOut) {
        this.checkedOut = checkedOut;
    }

    /**
     * Gets the list of amenities used.
     *
     * @return the list of amenities
     */
    public ArrayList<Amenity> getAmenitiesUsed() {
        return amenitiesUsed;
    }

    /**
     * Sets the list of amenities used.
     *
     * @param amenitiesUsed the amenities list to set
     */
    public void setAmenitiesUsed(
        ArrayList<Amenity> amenitiesUsed) {
        this.amenitiesUsed = amenitiesUsed;
    }

    /**
     * Returns a string representation of the
     * reservation.
     *
     * @return formatted string with reservation
     *         details
     */
    @Override
    public String toString() {
        return "Reservation: " + guest.getName()
            + " | Room " + room.getRoomNumber()
            + " (" + room.getRoomName() + ")"
            + " | " + nights + " nights"
            + " | " + checkInDate
            + " to " + checkOutDate;
    }
}
