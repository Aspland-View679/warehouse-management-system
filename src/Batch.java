/**
 * A part and how many of them.
 */
public class Batch implements Comparable<Batch> {
    // The part code.
    private final int partCode;
    // The number of this part.
    private int quantity;

    /**
     * A part and a number of items.
     * @param partCode The part code.
     * @param quantity The number of items of this part code.
     */
    public Batch(int partCode, int quantity) {
        this.partCode = partCode;
        this.quantity = quantity;
    }

    /**
     * Get the part code.
     * @return The part code.
     */
    public int getPartCode() {
        return partCode;
    }

    /**
     * Get the quantity.
     * @return The quantity.
     */
    public int getQuantity() {
        return quantity;
    }

    @Override
    public int compareTo(Batch other) {
        return partCode - other.partCode;
    }
}