/**
 * Represents a hotel room at the North Shore Hotel.
 * Each room has a number, name, type, nightly rate,
 * and availability status.
 *
 * @author North Shore Hotel
 * @version 1.0
 */
public class Room {

    /** The room number. */
    private int roomNumber;

    /** The name of the room (e.g. "Lakeside Suite"). */
    private String roomName;

    /** The type of room (e.g. "Suite", "Standard"). */
    private String roomType;

    /** The nightly rate in dollars. */
    private double nightlyRate;

    /** Whether the room is currently available. */
    private boolean available;

    /**
     * Default constructor. Creates a standard room
     * with default values.
     */
    public Room() {
        this.roomNumber = 0;
        this.roomName = "Unassigned";
        this.roomType = "Standard";
        this.nightlyRate = 100.00;
        this.available = true;
    }

    /**
     * Parameterized constructor for creating a room
     * with specific details.
     *
     * @param roomNumber the room number
     * @param roomName   the name of the room
     * @param roomType   the type of the room
     * @param nightlyRate the cost per night
     * @param available  whether the room is available
     */
    public Room(int roomNumber, String roomName,
                String roomType, double nightlyRate,
                boolean available) {
        this.roomNumber = roomNumber;
        this.roomName = roomName;
        this.roomType = roomType;
        this.nightlyRate = nightlyRate;
        this.available = available;
    }

    /**
     * Gets the room number.
     *
     * @return the room number
     */
    public int getRoomNumber() {
        return roomNumber;
    }

    /**
     * Sets the room number.
     *
     * @param roomNumber the room number to set
     */
    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    /**
     * Gets the room name.
     *
     * @return the room name
     */
    public String getRoomName() {
        return roomName;
    }

    /**
     * Sets the room name.
     *
     * @param roomName the room name to set
     */
    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    /**
     * Gets the room type.
     *
     * @return the room type
     */
    public String getRoomType() {
        return roomType;
    }

    /**
     * Sets the room type.
     *
     * @param roomType the room type to set
     */
    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    /**
     * Gets the nightly rate.
     *
     * @return the nightly rate in dollars
     */
    public double getNightlyRate() {
        return nightlyRate;
    }

    /**
     * Sets the nightly rate.
     *
     * @param nightlyRate the nightly rate to set
     */
    public void setNightlyRate(double nightlyRate) {
        this.nightlyRate = nightlyRate;
    }

    /**
     * Checks if the room is available.
     *
     * @return true if the room is available
     */
    public boolean isAvailable() {
        return available;
    }

    /**
     * Sets the availability of the room.
     *
     * @param available the availability to set
     */
    public void setAvailable(boolean available) {
        this.available = available;
    }

    /**
     * Returns a string representation of the room.
     *
     * @return formatted string with room details
     */
    @Override
    public String toString() {
        return "Room " + roomNumber + " ("
            + roomName + ") - " + roomType
            + " | $" + String.format("%.2f", nightlyRate)
            + "/night | "
            + (available ? "Available" : "Occupied");
    }
}
