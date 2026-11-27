import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLTimeoutException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

    /**
     * Application entry point.
     * The main method connects to the database and retrieves
     * objects that store all the data from the database.
     */
    public class Main {
        // A random number generator.
        private final static Random rand = new Random();
        // Access to the database.
        private static DatabaseHandler databaseHandler = null;

        /**
         * Read tables from the database and support some operations on the data.
         *
         * @param args Not used.
         * @throws SQLException If there are problems accessing the database.
         */
        public static void main(String[] args) throws SQLException {
            setup();

            AllParts allParts = databaseHandler.readParts();
            Warehouse theWarehouse = databaseHandler.readWarehouse();

            demonstratePartLookup(theWarehouse); // This will print the locations of a random part each time
            listPartTypes(databaseHandler);
            calculateOrderCosts(databaseHandler);
            checkOrderAvailability();
            createRestockOrder(databaseHandler);
            createShortageOrder();
            generatePickList();
            receiveDelivery(databaseHandler);
        }

        /**
         * Demonstrate warehouse part lookup.
         */
        public static void demonstratePartLookup(Warehouse theWarehouse) {
            System.out.println("demonstratePartLookup");

            // Print the locations of a random part.
            List<Integer> availableParts = theWarehouse.getAvailablePartCodes();
            if (!availableParts.isEmpty()) {
                int index = rand.nextInt(availableParts.size());
                int partCode = availableParts.get(index);
                List<Location> locationsOfPart = theWarehouse.findPart(partCode);
                System.out.printf("findPart: Part %s is at location(s): %s%n", partCode, locationsOfPart);
            } else {
                System.out.println("No parts available.");
            }

            System.out.println("=== End of demonstratePartLookup");
            System.out.println();
        }

        /**
         * Get the contents of the partTypes table and print the pairs.
         *
         * @throws SQLException If there is an error accessing the database.
         */
        private static void listPartTypes(DatabaseHandler databaseHandler) throws SQLException {
            System.out.println("listPartTypes");
            // Not yet implemented.

            System.out.println("=== End of listPartTypes");
            System.out.println();
        }

        /**
         * Calculate the cost of each customer order.
         */
        private static void calculateOrderCosts(DatabaseHandler databaseHandler) throws SQLException {
            System.out.println("calculateOrderCosts");
            // Not yet implemented.

            System.out.println("=== End of calculateOrderCosts");
            System.out.println();
        }

        /**
         * Check which unfilled orders can be filled.
         */
        public static void checkOrderAvailability() {
            System.out.println("checkOrderAvailability");
            // Not yet implemented.

            System.out.println("=== End of checkOrderAvailability");
            System.out.println();
        }

        /**
         * Create a purchase order for any parts not currently in stock.
         *
         * @param databaseHandler The database handler.
         */
        private static void createRestockOrder(DatabaseHandler databaseHandler) throws SQLException {
            System.out.println("createRestockOrder");
            // Not yet implemented.

            System.out.println("=== End of createRestockOrder");
            System.out.println();
        }

        /**
         * Generate a purchase order for an unfilled order that cannot be filled.
         * Only order parts from the customer order for which there are not
         * enough in the warehouse.
         */
        public static void createShortageOrder() {
            System.out.println("createShortageOrder");
            // Not yet implemented.

            System.out.println("=== End of createShortageOrder");
            System.out.println();
        }

        /**
         * Generate a pick list for at least one customer order that
         * can be fulfilled.
         */
        public static void generatePickList() {
            System.out.println("generatePickList");
            // Not yet implemented.

            System.out.println("=== End of generatePickList");
            System.out.println();
        }

        /**
         * Store the contents of a random delivery in the warehouse.
         */
        public static void receiveDelivery(DatabaseHandler databaseHandler) throws SQLException {
            System.out.println("receiveDelivery");
            // Not yet implemented.

            System.out.println("=== End of receiveDelivery");
            System.out.println();
        }

        /**
         * Set up the connection to the database.
         * If the connection fails, the program will exit.
         */
        private static void setup() {
            try {
                databaseHandler = new DatabaseHandler();
            } catch (SQLTimeoutException e) {
                System.err.println("Failed to connect to the database.");
                System.exit(1);
            } catch (SQLException | ClassNotFoundException e) {
                System.err.println("Failed to access the database: " + e);
                System.exit(1);
            }
        }
    }