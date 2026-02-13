/**
 * Represents an amenity offered by the
 * North Shore Hotel. Amenities include services
 * such as kayak rentals, guided hikes, spa
 * treatments, dining, cleaning, and maintenance.
 *
 * @author North Shore Hotel
 * @version 1.0
 */
public class Amenity {

    /** The name of the amenity. */
    private String name;

    /** The category (e.g. "Recreation", "Dining"). */
    private String category;

    /** The cost of the amenity in dollars. */
    private double cost;

    /** A description of the amenity. */
    private String description;

    /**
     * Default constructor. Creates an amenity with
     * default values.
     */
    public Amenity() {
        this.name = "Unknown";
        this.category = "General";
        this.cost = 0.00;
        this.description = "No description";
    }

    /**
     * Parameterized constructor for creating an
     * amenity with specific details.
     *
     * @param name        the name of the amenity
     * @param category    the category of the amenity
     * @param cost        the cost in dollars
     * @param description a brief description
     */
    public Amenity(String name, String category,
                   double cost, String description) {
        this.name = name;
        this.category = category;
        this.cost = cost;
        this.description = description;
    }

    /**
     * Gets the name of the amenity.
     *
     * @return the amenity name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the amenity.
     *
     * @param name the amenity name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the category of the amenity.
     *
     * @return the amenity category
     */
    public String getCategory() {
        return category;
    }

    /**
     * Sets the category of the amenity.
     *
     * @param category the category to set
     */
    public void setCategory(String category) {
        this.category = category;
    }

    /**
     * Gets the cost of the amenity.
     *
     * @return the cost in dollars
     */
    public double getCost() {
        return cost;
    }

    /**
     * Sets the cost of the amenity.
     *
     * @param cost the cost to set
     */
    public void setCost(double cost) {
        this.cost = cost;
    }

    /**
     * Gets the description of the amenity.
     *
     * @return the description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of the amenity.
     *
     * @param description the description to set
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Returns a string representation of the amenity.
     *
     * @return formatted string with amenity details
     */
    @Override
    public String toString() {
        return name + " (" + category + ") - $"
            + String.format("%.2f", cost)
            + " | " + description;
    }
}
