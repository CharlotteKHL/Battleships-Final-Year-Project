package battleships.game;

import java.util.List;
import java.util.Scanner;

public class AsciiGameView {
    private String currentMove = "";
    private PegType currentResult = PegType.NONE;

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

    public void printShipGrid(int[][] grid, List<Ship> ships) {
        int currRow = 0;
        String output = "";

        output = output + "* ";
        for(int j = 0; j < grid[0].length; j++){
            output = output + " " + (char)('A' + j);
        }
        output = output + "\n";

        for(int[] row : grid){
            output = output + currRow + " ";
            output = output + "[ ";
            for(int item : row){
                
                switch(item){
                    case 0:
                        output = output + " ";
                        break;
                    default:
                        int current = item;
                        if (item < 0){
                            current = item*-1;
                        }
                        switch(ships.get(current-1).getOrientation()){
                            case HORIZONTAL -> {
                                if (item < 0){
                                    output = output + "x";
                                } else{
                                    output = output + "=";
                                }
                        }
                            default -> {
                                if (item < 0){
                                    output = output + "x";
                                } else{
                                    output = output + "‖";
                                }
                        }
                        }
                        break;

                }

            }
            output = output + " ]";
            output = output + "\n";
            currRow++;
        }

        System.out.println(output);
    }

    public void RoundMenu() {
        Scanner input = new Scanner(System.in);
        System.out.println("Input the space of your next move:");

        String move = input.nextLine();
        currentMove = move;
        input.close();

    }

    public String getCurrentMove(){
        return currentMove;
    }

    public void setCurrentResult(PegType result) {
        currentResult = result;
    }

    public void printCurrentResult() {
        switch(currentResult){
            case HIT -> System.out.println("A hit!");
            default -> System.out.println("A miss!");
        }
    }

}
