package battleships.game;

import java.util.List;
import java.util.Scanner;

/**
 * View class to represent the game UI in Ascii to the user.
 */
public class AsciiGameView {

    private String currentMove = "";
    private PegType currentResult = PegType.NONE;
    private String errorMessage = "";
    private String winner = "None";
    private String enemyMove = "";
    private String enemyResult = "";

    /**
     * Method to print out a PegGrid in a specific form.
     *
     * @param grid The PegGrid to be printed out
     */
    public void printPegGrid(PegType[][] grid) {
        String output = "";
        int currRow = 0;
        output = output + "* ";
        for (int j = 0; j < grid[0].length; j++) {
            output = output + " " + (char) ('A' + j);
        }
        output = output + "\n";
        for (PegType[] row : grid) {
            output = output + currRow + " ";
            for (PegType peg : row) {
                switch (peg) {
                    case HIT:
                        output = output + " " + "X"; // X denotes a hit on the peg board
                        break;
                    case MISS:
                        output = output + " " + "O"; // O denotes a miss on the peg board
                        break;
                    default:
                        output = output + "[]"; // default space where no peg has been placed
                        break;
                }
            }
            currRow++;
            output = output + "\n";
        }

        System.out.println(output);
    }

    /**
     * Method to print out a ShipGrid in a specific form.
     *
     * @param grid The ShipGrid to be printed out
     * @param ships The list of ships placed on the associated ShipGrid
     */
    public void printShipGrid(int[][] grid, List<Ship> ships) {
        int currRow = 0;
        String output = "";

        output = output + "* ";
        for (int j = 0; j < grid[0].length; j++) {
            output = output + " " + (char) ('A' + j);
        }
        output = output + "\n";

        for (int[] row : grid) {
            output = output + currRow + " ";
            output = output + "[ ";
            for (int item : row) {

                switch (item) {
                    case 0:
                        output = output + " ";
                        break;
                    default:
                        int current = item;
                        if (item < 0) {
                            current = item * -1;
                        }
                        switch (ships.get(current - 1).getOrientation()) {
                            case HORIZONTAL -> {
                                if (item < 0) {
                                    output = output + "x"; // x denotes part of ship destroyed
                                } else {
                                    output = output + "<"; // horizontal ship prints from left to right
                                }
                            }
                            default -> {
                                if (item < 0) {
                                    output = output + "x"; // x denotes part of ship destroyed
                                } else {
                                    output = output + "^"; // vertical ship prints from top to bottom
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

    /**
     * Method to get the next move from the user.
     */
    public void RoundMenu(Scanner input) {
        System.out.println("Input the space of your next move:");
        String move = input.nextLine();
        currentMove = move;
    }

    /**
     * Method to print a message to the user to let them know the result of
     * their most recent move.
     */
    public void printCurrentResult() {
        switch (currentResult) {
            case HIT ->
                System.out.println("A hit!" + "\nThe enemy has attacked " + enemyMove + ", " + enemyResult);
            default ->
                System.out.println("A miss!" + "\nThe enemy has attacked " + enemyMove + ", " + enemyResult);
        }
    }

    /**
     * Getter for the users current move.
     *
     * @return The users current move as a gridspace, e.g. "A1"
     */
    public String getCurrentMove() {
        return currentMove;
    }

    /**
     * Setter for the result of the users move.
     *
     * @param result The PegType, HIT or MISS, as result of the users move
     */
    public void setCurrentResult(PegType result) {
        currentResult = result;
    }

    /**
     * Setter for any error messages that need to be displayed to the user.
     *
     * @param message The error message to be displayed to the user
     */
    public void setErrorMessage(String message) {
        errorMessage = message;
    }

    /**
     * Prints out the error message for the user.
     */
    public void printErrorMessage() {
        System.out.println("Error: " + errorMessage);
    }

    /**
     * Setter for the current winner.
     *
     * @param winner The winner to present to the user
     */
    public void setWinner(String winner) {
        this.winner = winner;
    }

    /**
     * Method to format and print the current winner to the user.
     *
     */
    public void printWinner() {
        if ("Player".equals(winner)) {
            System.out.println("Congrats, you won!");
        } else if ("Enemy".equals(winner)) {
            System.out.println("Better luck next time, you lost!");
        } else {
            System.out.println("Keep playing, there is no winner yet");
        }
    }

    /**
     * Setter for the enemys move for the current round.
     *
     * @param gridSpace The grid space the enemy has chosen to attack for the
     * round
     * @param result The result of the enemies attack, HIT or MISS
     */
    public void setEnemyMove(String gridSpace, PegType result) {
        enemyMove = gridSpace;
        switch (result) {
            case HIT:
                enemyResult = "your ship was hit!";
                break;
            default:
                enemyResult = "they have missed!";
        }
    }

}
