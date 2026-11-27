import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Warehouse {
    private Batch[][] grid;

    public Warehouse() {
        // Initialize the grid with appropriate size
        grid = new Batch[10][10]; // Example size, adjust as needed
    }

    public List<Integer> getAvailablePartCodes() {
        List<Integer> partCodes = new ArrayList<>();
        for (Batch[] row : grid) {
            for (Batch batch : row) {
                if (batch != null && !partCodes.contains(batch.getPartCode())) {
                    partCodes.add(batch.getPartCode());
                }
            }
        }
        return partCodes;
    }

    public List<Location> findPart(int partCode) {
        List<Location> locations = new ArrayList<>();
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                if (grid[row][col] != null && grid[row][col].getPartCode() == partCode) {
                    locations.add(new Location(row, col));
                }
            }
        }
        return locations;
    }

    public Batch getBatchAt(Location location) {
        return grid[location.getRow()][location.getCol()];
    }

    public List<Location> getPartLocations() {
        List<Location> locations = new ArrayList<>();
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                if (grid[row][col] != null) {
                    locations.add(new Location(row, col));
                }
            }
        }
        return locations;
    }

    public void populateWarehouse(List<String> data) {
        for (String entry : data) {
            // Parse the entry string and populate the warehouse
            // Example entry format: "row: 1, col: 2, partCode: 123, quantity: 10"
            String[] parts = entry.split(", ");
            int row = Integer.parseInt(parts[0].split(": ")[1]);
            int col = Integer.parseInt(parts[1].split(": ")[1]);
            int partCode = Integer.parseInt(parts[2].split(": ")[1]);
            int quantity = Integer.parseInt(parts[3].split(": ")[1]);

            // Add the parsed data to the warehouse
            // Assuming you have a method to add parts to the warehouse
            addPart(row, col, partCode, quantity);
        }
    }

    private void addPart(int row, int col, int partCode, int quantity) {
        // Implementation to add a part to the warehouse
    }

    public Warehouse readWarehouse(Connection connection) throws SQLException {
        Warehouse warehouse = new Warehouse();
        List<String> data = new ArrayList<>();

        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery("SELECT * FROM warehouse");

        while (resultSet.next()) {
            int row = resultSet.getInt("row"); // Replace 'row' with the actual column name
            int col = resultSet.getInt("col"); // Replace 'col' with the actual column name
            int partCode = resultSet.getInt("partCode"); // Replace 'partCode' with the actual column name
            int quantity = resultSet.getInt("quantity"); // Replace 'quantity' with the actual column name
            data.add(String.format("row: %d, col: %d, partCode: %d, quantity: %d", row, col, partCode, quantity));
        }

        resultSet.close();
        statement.close();

        warehouse.populateWarehouse(data);
        return warehouse;
    }
}