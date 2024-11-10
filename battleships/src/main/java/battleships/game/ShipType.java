package battleships.game;

public enum ShipType {
    SUBMARINE(3), 
    DESTROYER(2);

    public final int length;

    private ShipType(int length){
        this.length = length;
    }

}
