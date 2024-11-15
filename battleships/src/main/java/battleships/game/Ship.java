package battleships.game;

public class Ship {
    private String start;
    private ShipType type;
    private int length;
    private Orientation orientation;
    private Boolean destroyed = false;

    public Ship(ShipType type, Orientation orientation, String start){
        this.type = type;
        this.orientation = orientation;
        this.length = type.length;
        this.start = start;
    }

    public int getLength() {
        return length;
    }

    public Boolean getDestroyed() {
        return destroyed;
    }

    public String getStart(){
        return start;
    }

    public Orientation getOrientation(){
        return orientation;
    }

    public ShipType getType(){
        return type;
    }

}
