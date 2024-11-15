package battleships.game;

public class Ship {
    private String start;
    private ShipType type;
    private int length;
    private Orientation orientation;
    private Boolean destroyed = false;
    private int partsDestroyed;

    public Ship(ShipType type, Orientation orientation, String start){
        this.type = type;
        this.orientation = orientation;
        this.length = type.length;
        this.start = start;
        this.partsDestroyed = length;
    }

    public int updateDestroyed(){
        partsDestroyed--;
        if(partsDestroyed == 0){
            destroyed = true;
        }
        return partsDestroyed;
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

    public int getPartsDestroyed(){
        return partsDestroyed;
    }

}
