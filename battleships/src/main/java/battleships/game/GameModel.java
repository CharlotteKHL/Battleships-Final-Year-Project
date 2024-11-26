package battleships.game;

public class GameModel {
    private int size;
    private final String INVALIDGRIDSIZEEXCEPTION = "Invalid grid size, must be between 3 and 10";

    public GameModel(){}

    public GameModel(int size) throws InvalidGridSizeException{
        if(size < 3 || size > 10){
            throw new InvalidGridSizeException(INVALIDGRIDSIZEEXCEPTION);
        }
        this.size = size;
    }

    public int getSize(){
        return size;
    }
}
