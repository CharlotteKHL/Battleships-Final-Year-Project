package battleships.game;

public class AsciiGameView {

    public void printPegGrid(PegType[][] grid) {
        String output = "";
        int currRow = 0;
        output = output + "* ";
        for(int j = 0; j < grid[0].length; j++){
            output = output + " " + (char)('A' + j);
        }
        output = output + "\n";
        for(PegType[] row : grid){
            output = output + currRow + " ";
            for(PegType peg : row){
                switch (peg) {
                    case HIT:
                        output = output + " " + "X";
                        break;
                    case MISS:
                        output = output + " " + "O";
                        break;
                    default:
                        output = output + "[]";
                        break;
                }
        }
        currRow++;
        output = output + "\n";
       }

       System.out.println(output);
    }

}
