import java.util.Collection;
import java.util.TreeMap;

/**
 * Manages a collection of Part objects.
 */
public class AllParts {
    private TreeMap<Integer, Part> partsMap = new TreeMap<>();

    /**
     * Returns all the parts in the map.
     * @return A collection of all parts.
     */
    public Collection<Part> getParts() {
        return partsMap.values();
    }

    /**
     * Adds a part to the map.
     * @param part The part to add.
     */
    public void addPart(Part part) {
        partsMap.put(part.partCode(), part);
    }

    /**
     * Prints all the parts in the map.
     */
    public void printParts() {
        for (Part part : partsMap.values()) {
            System.out.println(part);
        }
    }
}