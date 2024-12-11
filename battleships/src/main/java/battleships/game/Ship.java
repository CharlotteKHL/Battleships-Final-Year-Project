package battleships.game;

/**
 * Class to represent Ships on the grid.
 */
public class Ship {

    private String start;
    private final ShipType type;
    private final int length;
    private final Orientation orientation;
    private Boolean destroyed = false;
    private int partsDestroyed;

    /**
     * Constructor for Ships.
     *
     * @param type is the type of Ship from Enum class ShipType
     * @param orientation is the orientation the ship should place on the grid,
     * from Enum class Orientation
     * @param start is the point on the grid the ship starts from
     */
    public Ship(ShipType type, Orientation orientation, String start) {
        this.type = type;
        this.orientation = orientation;
        this.length = type.length;
        this.start = start;
        this.partsDestroyed = length;
    }

    /**
     * Method to update the ship when it has been hit, if all parts are
     * destroyed the ship will be set to destroyed.
     *
     * @return the number of parts still intact after being hit
     */
    public int updateDestroyed() {
        partsDestroyed--; // starts at length of the ship, for every part destroyed decreases - represents the parts left to destroy
        if (partsDestroyed == 0) {
            destroyed = true;
        }
        return partsDestroyed;
    }

    /**
     * Getter for Ship length.
     *
     * @return the Ships length
     */
    public int getLength() {
        return length;
    }

    /**
     * Getter to check if the Ship is destroyed.
     *
     * @return true if the Ship is destroyed
     */
    public Boolean getDestroyed() {
        return destroyed;
    }

    /**
     * Getter for where the Ship starts on the grid.
     *
     * @return the place on the grid where the ship starts, such as "A1"
     */
    public String getStart() {
        return start;
    }

    /**
     * Getter for orientation of the Ship.
     *
     * @return the orientation of the Ship on the grid from the class
     * Orientation
     */
    public Orientation getOrientation() {
        return orientation;
    }

    /**
     * Getter for the type of the Ship.
     *
     * @return the type of the Ship from class ShipType
     */
    public ShipType getType() {
        return type;
    }

    /**
     * Getter for the number of parts that have not been destroyed.
     *
     * @return the number of parts that have not been destroyed
     */
    public int getPartsDestroyed() {
        return partsDestroyed;
    }

    public void setStart(String start) {
        this.start = start;
    }

}
