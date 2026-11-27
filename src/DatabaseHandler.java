import java.sql.*;
import java.util.List;
import java.util.ArrayList;

public class DatabaseHandler {
    private static final int ROWS = 20, COLS = 30;
    private final Connection connection;
    private Warehouse warehouse;

    public DatabaseHandler() throws ClassNotFoundException, SQLException {
        Class.forName("org.sqlite.JDBC");
        String database = "warehousedata.sqlite";
        String url = "jdbc:sqlite:" + database;

        DriverManager.setLoginTimeout(1);
        connection = DriverManager.getConnection(url);
    }

    public AllParts readParts() throws SQLException {
        // Implementation to read parts from the database
        return new AllParts();
    }

    public Warehouse readWarehouse() throws SQLException {
        Warehouse warehouse = new Warehouse();
        List<String> data = new ArrayList<>();

        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery("SELECT * FROM warehouse");

        while (resultSet.next()) {
            int row = resultSet.getInt("row");
            int col = resultSet.getInt("col");
            int partCode = resultSet.getInt("partCode");
            int quantity = resultSet.getInt("quantity");
            data.add(String.format("row: %d, col: %d, partCode: %d, quantity: %d", row, col, partCode, quantity));
        }

        resultSet.close();
        statement.close();

        warehouse.populateWarehouse(data);
        return warehouse;
    }

    public void readPurchaseOrders() throws SQLException {
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery("select * from purchaseOrders");
        while (resultSet.next()) {
            int orderNumber = resultSet.getInt("purchaseOrderNumber");
            Date dateOrdered = new Date(resultSet.getString("dateOrdered"));
            boolean fulfilled = resultSet.getString("fulfilled").equals("Y");
            System.out.printf("Order: %d, Date: %s, Fulfilled: %b%n", orderNumber, dateOrdered, fulfilled);
        }
        resultSet.close();
        statement.close();
    }

    public void readDeliveries() throws SQLException {
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery("select * from deliveries");
        while (resultSet.next()) {
            int deliveryNumber = resultSet.getInt("deliveryNumber");
            Date dateDelivered = new Date(resultSet.getString("dateDelivered"));
            boolean fulfilled = resultSet.getString("fulfilled").equals("Y");
            System.out.printf("Delivery: %d, Date: %s, In the warehouse: %b%n", deliveryNumber, dateDelivered, fulfilled);
        }
        resultSet.close();
        statement.close();
    }

    public void readOrderItems(String tableName) throws SQLException {
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery("select * from " + tableName);
        String orderNumberColumn = switch (tableName) {
            case "customerOrderItems" -> "orderNumber";
            case "purchaseOrderItems" -> "purchaseOrderNumber";
            case "deliveryItems" -> "deliveryNumber";
            default -> throw new IllegalStateException("Unexpected table name: " + tableName);
        };
        while (resultSet.next()) {
            int orderNumber = resultSet.getInt(orderNumberColumn);
            int partCode = resultSet.getInt("partCode");
            int quantity = resultSet.getInt("quantity");
            System.out.printf("Order number: %d, part code: %d, quantity: %d%n", orderNumber, partCode, quantity);
        }
        resultSet.close();
        statement.close();
    }

    public void setCustomerOrderFulfilled(int orderNumber) throws SQLException {
        setFulfilled("customerOrders", "orderNumber", orderNumber);
    }

    public void setDeliveryFulfilled(int deliveryNumber) throws SQLException {
        setFulfilled("deliveries", "deliveryNumber", deliveryNumber);
    }

    public void setPurchaseOrderFulfilled(int purchaseOrderNumber) throws SQLException {
        setFulfilled("purchases", "purchaseOrderNumber", purchaseOrderNumber);
    }

    public void updateWarehouseFromDelivery(Warehouse theWarehouse, int deliveryNumber) {
        try {
            updateWarehouse(theWarehouse);
            setDeliveryFulfilled(deliveryNumber);
        } catch (SQLException e) {
            System.err.println("Failed to update the warehouse from a delivery: " + e);
        }
    }

    public void updateWarehouseFromCustomerOrder(Warehouse theWarehouse, int orderNumber) {
        try {
            updateWarehouse(theWarehouse);
            setCustomerOrderFulfilled(orderNumber);
        } catch (SQLException e) {
            System.err.println("Failed to update the warehouse from a customer order: " + e);
        }
    }

    private void updateWarehouse(Warehouse theWarehouse) throws SQLException {
        try (Statement statement = connection.createStatement()) {
            statement.executeUpdate("delete from warehouse");
            // Warehouse persistence is not yet implemented.
//            List<Location> partLocations = theWarehouse.getPartLocations();
//            for (Location theLocation : partLocations) {
//                Batch aBatch = theWarehouse.getBatchAt(theLocation);
//                if (statement.executeUpdate(
//                        String.format("insert into warehouse values ('%d,%d', %d, %d)",
//                                theLocation.getRow(), theLocation.getCol(),
//                                aBatch.getPartCode(), aBatch.getQuantity())) != 1) {
//                    System.err.println("Failed to insert " + aBatch + " into the warehouse.");
//                }
//            }
            
        }
    }

    private void setFulfilled(String table, String columnName, int number) throws SQLException {
        Statement statement = connection.createStatement();
        String sql = String.format("update %s set fulfilled = 'Y' where %s = %d", table, columnName, number);
        int response = statement.executeUpdate(sql);
        statement.close();
        if (response != 1) {
            throw new SQLException(String.format("Failed to update the fulfilled column of table %s where %s = %d.", table, columnName, number));
        }
    }

    public Warehouse getWarehouse() throws SQLException {
        if (warehouse == null) {
            warehouse = readWarehouse();
        }
        return warehouse;
    }

    public void checkColumnNames() throws SQLException {
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery("PRAGMA table_info(warehouse)");

        while (resultSet.next()) {
            String columnName = resultSet.getString("name");
            System.out.println("Column name: " + columnName);
        }

        resultSet.close();
        statement.close();
    }

    public static void main(String[] args) {
        try {
            DatabaseHandler dbHandler = new DatabaseHandler();
            dbHandler.checkColumnNames();
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }
}