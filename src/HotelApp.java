/**
 * Main application class for the North Shore Hotel
 * reservation system. This class simulates two
 * different customers reserving rooms, using
 * amenities, and receiving their final bills.
 *
 * @author North Shore Hotel
 * @version 1.0
 */
public class HotelApp {

    /**
     * Main method that runs the hotel simulation.
     * Creates two guests, reserves two different
     * rooms, adds amenities including dining,
     * cleaning, and maintenance, then prints
     * separate bills for each guest.
     *
     * @param args command line arguments (unused)
     */
    public static void main(String[] args) {

        System.out.println(
            "=================================");
        System.out.println(
            "  NORTH SHORE HOTEL SYSTEM");
        System.out.println(
            "=================================");
        System.out.println();

        // --- Create two rooms ---
        Room room404 = new Room(
            404, "Lakeside Suite", "Suite",
            150.00, true);
        Room room210 = new Room(
            210, "Mountain View Room", "Deluxe",
            120.00, true);

        System.out.println("Available Rooms:");
        System.out.println(room404);
        System.out.println(room210);
        System.out.println();

        // --- Create two guests ---
        Guest guest1 = new Guest(
            "Erik the Red",
            "erik@vikings.com",
            "555-123-4567", 1001);
        Guest guest2 = new Guest(
            "Leif Erikson",
            "leif@explorers.com",
            "555-987-6543", 1002);

        System.out.println("Guests:");
        System.out.println(guest1);
        System.out.println(guest2);
        System.out.println();

        // --- Create reservations ---
        Reservation res1 = new Reservation(
            guest1, room404, 3,
            "2026-03-01", "2026-03-04");
        Reservation res2 = new Reservation(
            guest2, room210, 5,
            "2026-03-02", "2026-03-07");

        System.out.println("Reservations:");
        System.out.println(res1);
        System.out.println(res2);
        System.out.println();

        // --- Check in both guests ---
        res1.checkIn();
        res2.checkIn();
        System.out.println(
            guest1.getName() + " checked in.");
        System.out.println(
            guest2.getName() + " checked in.");
        System.out.println();

        // --- Guest 1 uses amenities ---
        // Recreation amenities
        Amenity kayak = new Amenity(
            "Kayak Rental", "Recreation",
            45.00,
            "Full-day kayak on the lake");
        Amenity hike = new Amenity(
            "Guided Hike", "Recreation",
            30.00,
            "2-hour guided nature hike");

        // Dining amenity
        Amenity breakfast1 = new Amenity(
            "Breakfast Buffet", "Dining",
            15.00,
            "Full breakfast buffet");

        res1.addAmenity(kayak);
        res1.addAmenity(hike);
        res1.addAmenity(breakfast1);

        System.out.println(
            guest1.getName()
            + " used amenities:");
        System.out.println("  - " + kayak);
        System.out.println("  - " + hike);
        System.out.println("  - " + breakfast1);
        System.out.println();

        // --- Guest 2 uses amenities ---
        // Recreation amenity
        Amenity spa = new Amenity(
            "Spa Treatment", "Recreation",
            85.00,
            "60-minute relaxation massage");

        // Dining amenities
        Amenity dinner = new Amenity(
            "Dinner Buffet", "Dining",
            35.00,
            "Full dinner buffet");
        Amenity roomService = new Amenity(
            "Room Service Lunch", "Dining",
            28.00,
            "Lunch delivered to room");

        // Cleaning amenity
        Amenity cleaning = new Amenity(
            "Extra Cleaning", "Cleaning",
            20.00,
            "Additional room cleaning");

        // Maintenance request
        Amenity maintenance = new Amenity(
            "AC Repair Request", "Maintenance",
            0.00,
            "Fix air conditioning unit");

        res2.addAmenity(spa);
        res2.addAmenity(dinner);
        res2.addAmenity(roomService);
        res2.addAmenity(cleaning);
        res2.addAmenity(maintenance);

        System.out.println(
            guest2.getName()
            + " used amenities:");
        System.out.println("  - " + spa);
        System.out.println("  - " + dinner);
        System.out.println("  - " + roomService);
        System.out.println("  - " + cleaning);
        System.out.println("  - " + maintenance);
        System.out.println();

        // --- Check out both guests ---
        res1.checkOut();
        res2.checkOut();
        System.out.println(
            guest1.getName() + " checked out.");
        System.out.println(
            guest2.getName() + " checked out.");

        // --- Generate and print bills ---
        Bill bill1 = new Bill(res1);
        Bill bill2 = new Bill(res2);

        System.out.println(
            "=================================");
        System.out.println(
            "          BILLS");
        System.out.println(
            "=================================");

        System.out.println(bill1.generateBill());
        System.out.println(bill2.generateBill());

        System.out.println(
            "=================================");
        System.out.println(
            "  Thank you for staying at");
        System.out.println(
            "  the North Shore Hotel!");
        System.out.println(
            "=================================");
    }
}
