import java.util.ArrayList;

/**
 * Represents a bill for a guest's stay at the
 * North Shore Hotel. The bill itemizes room charges,
 * amenities, dining, cleaning, and maintenance
 * requests, and calculates the total amount due.
 *
 * @author North Shore Hotel
 * @version 1.0
 */
public class Bill {

    /** The reservation this bill is for. */
    private Reservation reservation;

    /** The total amount due. */
    private double totalAmount;

    /** Whether the bill has been paid. */
    private boolean paid;

    /**
     * Default constructor. Creates an empty bill
     * with default values.
     */
    public Bill() {
        this.reservation = new Reservation();
        this.totalAmount = 0.00;
        this.paid = false;
    }

    /**
     * Parameterized constructor that creates a bill
     * from an existing reservation and calculates
     * the total.
     *
     * @param reservation the reservation to bill
     */
    public Bill(Reservation reservation) {
        this.reservation = reservation;
        this.totalAmount =
            reservation.calculateTotal();
        this.paid = false;
    }

    /**
     * Generates and returns a formatted bill string
     * that lists all charges for the guest's stay.
     *
     * @return the formatted bill as a string
     */
    public String generateBill() {
        StringBuilder sb = new StringBuilder();
        Guest guest = reservation.getGuest();
        Room room = reservation.getRoom();
        int nights = reservation.getNights();
        double stayCost =
            room.getNightlyRate() * nights;

        String divider =
            "---------------------------";

        sb.append("\n");
        sb.append("Guest: ");
        sb.append(guest.getName());
        sb.append("\n");
        sb.append("Room: ");
        sb.append(room.getRoomNumber());
        sb.append(" (");
        sb.append(room.getRoomName());
        sb.append(")");
        sb.append("\n");
        sb.append(divider);
        sb.append("\n");
        sb.append("Stay (");
        sb.append(nights);
        sb.append(" nights): $");
        sb.append(String.format("%.2f", stayCost));
        sb.append("\n");

        ArrayList<Amenity> amenities =
            reservation.getAmenitiesUsed();
        for (Amenity a : amenities) {
            sb.append(formatAmenityLine(a));
            sb.append("\n");
        }

        sb.append(divider);
        sb.append("\n");
        sb.append("TOTAL DUE: $");
        sb.append(
            String.format("%.2f", totalAmount));
        sb.append("\n");

        return sb.toString();
    }

    /**
     * Formats a single amenity line for the bill.
     * Uses the amenity category to determine the
     * label displayed on the bill.
     *
     * @param amenity the amenity to format
     * @return the formatted line string
     */
    private String formatAmenityLine(
        Amenity amenity) {
        String label;
        String cat = amenity.getCategory();
        if (cat.equals("Dining")) {
            label = "Dining";
        } else if (cat.equals("Cleaning")) {
            label = "Cleaning";
        } else if (cat.equals("Maintenance")) {
            label = "Maintenance";
        } else {
            label = "Amenity";
        }
        return label + ": " + amenity.getName()
            + " ($"
            + String.format("%.2f",
                amenity.getCost())
            + ")";
    }

    /**
     * Gets the reservation.
     *
     * @return the reservation
     */
    public Reservation getReservation() {
        return reservation;
    }

    /**
     * Sets the reservation.
     *
     * @param reservation the reservation to set
     */
    public void setReservation(
        Reservation reservation) {
        this.reservation = reservation;
    }

    /**
     * Gets the total amount.
     *
     * @return the total amount due
     */
    public double getTotalAmount() {
        return totalAmount;
    }

    /**
     * Sets the total amount.
     *
     * @param totalAmount the total amount to set
     */
    public void setTotalAmount(
        double totalAmount) {
        this.totalAmount = totalAmount;
    }

    /**
     * Checks if the bill has been paid.
     *
     * @return true if the bill is paid
     */
    public boolean isPaid() {
        return paid;
    }

    /**
     * Sets the paid status of the bill.
     *
     * @param paid the paid status to set
     */
    public void setPaid(boolean paid) {
        this.paid = paid;
    }

    /**
     * Returns a string representation of the bill.
     *
     * @return formatted string with bill summary
     */
    @Override
    public String toString() {
        return "Bill for "
            + reservation.getGuest().getName()
            + " | Total: $"
            + String.format("%.2f", totalAmount)
            + " | "
            + (paid ? "PAID" : "UNPAID");
    }
}
