import java.text.DecimalFormat;

/**
 * Represents a part in the inventory.
 * @param partCode The unique code of the part.
 * @param type The type of the part.
 * @param manufacturer The manufacturer of the part.
 * @param description The description of the part.
 * @param price The price of the part.
 */
public record Part(int partCode, String type, String manufacturer, String description, double price) implements Comparable<Part> {
    @Override
    public String toString() {
        DecimalFormat df = new DecimalFormat("0.00");
        return type + ": " + manufacturer + ", " + description + " costs £" + df.format(price);
    }

    @Override
    public int compareTo(Part other) {
        return Integer.compare(this.partCode, other.partCode);
    }
}