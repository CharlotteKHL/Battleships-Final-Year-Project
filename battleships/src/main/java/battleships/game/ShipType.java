package battleships.game;

/**
 * Enum class to represent ShipTypes.
 */
public enum ShipType {
    SUBMARINE(3),
    DESTROYER(2);

    public final int length;

    /**
     * Contructor for ship type.
     *
     * @param length is the length associated with the ship type, i.e. spaces
     * taken up by ship on the grid.
     */
    private ShipType(int length) {
        this.length = length;
    }

}
