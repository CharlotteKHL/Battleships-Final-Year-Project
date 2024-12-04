package battleships.game;

import java.util.Scanner;

import javax.swing.plaf.synth.SynthViewportUI;

import javax.swing.plaf.synth.SynthViewportUI;

public class GameController {
    private int round = 0;
    private AsciiGameView view;
    private GameModel model;

    public GameController(){}

    public AsciiGameView getView(){
        return view;
    }

    public GameModel getModel(){
        return model;
    }

    public void setup() throws InvalidGridSizeException, InvalidShipPlacementException, InvalidGridSpaceException {
        model = new GameModel(3);
        view = new AsciiGameView();

        Ship enemyDestroyer = new Ship(ShipType.DESTROYER, Orientation.VERTICAL, "C0");
        Ship enemySubmarine = new Ship(ShipType.SUBMARINE, Orientation.HORIZONTAL, "A2");

        model.updateEnemyShipGrid(enemyDestroyer);
        model.updateEnemyShipGrid(enemySubmarine);
    }

    public void playerSetup() {
        Scanner input = new Scanner(System.in);
        String orientation = "";
        String start = "";
        view.printShipGrid(model.getPlayerShipGrid().getGrid(), model.getPlayerShipGrid().getShips());

        while(!"H".equals(orientation) && !"V".equals(orientation)){
            System.out.println("What orientation do you want to place your destroyer (H/V)? [==]");
            orientation = input.nextLine();
        }

        boolean invalid = true;
        while(invalid){
            System.out.println("Where do you want to place your destroyer? [==]");
            start = input.nextLine();
            Ship playerDestroyer;

            if("H".equals(orientation)){
                playerDestroyer = new Ship(ShipType.DESTROYER, Orientation.HORIZONTAL, start);
            } else {
                playerDestroyer = new Ship(ShipType.DESTROYER, Orientation.VERTICAL, start);
            }
        
            try {
                model.updatePlayerShipGrid(playerDestroyer);
                invalid = false;
            } 
            catch (InvalidShipPlacementException | InvalidGridSpaceException e){
                System.out.println("Please make sure your ship stays within the grid");
            }

        }

        orientation = "";

        while(!"H".equals(orientation) && !"V".equals(orientation)){
            System.out.println("What orientation do you want to place your submarine (H/V)? [===]");
            orientation = input.nextLine();
        }

        invalid = true;
        while(invalid){
            System.out.println("Where do you want to place your submarine? [===]");
            start = input.nextLine();
            Ship playerSubmarine;

            if("H".equals(orientation)){
                playerSubmarine = new Ship(ShipType.SUBMARINE, Orientation.HORIZONTAL, start);
            } else {
                playerSubmarine = new Ship(ShipType.SUBMARINE, Orientation.VERTICAL, start);
            }
        
            try {
                model.updatePlayerShipGrid(playerSubmarine);
                invalid = false;
            } 
            catch (InvalidShipPlacementException | InvalidGridSpaceException e){
                System.out.println("Please make sure your ship stays within the grid");
            }

        }

        System.out.println("Your ship grid:");
        view.printShipGrid(model.getPlayerShipGrid().getGrid(), model.getPlayerShipGrid().getShips());
        input.close();

    }

    public void round() {
        System.out.println("Current peg board:");
        view.printPegGrid(model.getPlayerPegGrid().getGrid());

        try{
            switch(round){
                case 0:
                    model.updateEnemyPegGrid("A0");
                    view.setEnemyMove("A0", model.getEnemyPegGrid().checkPeg("A0"));
                    break;
                case 1:
                    model.updateEnemyPegGrid("B0");
                    view.setEnemyMove("B0", model.getEnemyPegGrid().checkPeg("B0"));
                    break;
                case 2:
                    model.updateEnemyPegGrid("C0");
                    view.setEnemyMove("C0", model.getEnemyPegGrid().checkPeg("C0"));
                    break;
                case 3:
                    model.updateEnemyPegGrid("A1");
                    view.setEnemyMove("A1", model.getEnemyPegGrid().checkPeg("A1"));
                    break;
                case 4:
                    model.updateEnemyPegGrid("B1");
                    view.setEnemyMove("B!", model.getEnemyPegGrid().checkPeg("B1"));
                    break;
                case 5:
                    model.updateEnemyPegGrid("C1");
                    view.setEnemyMove("C1", model.getEnemyPegGrid().checkPeg("C1"));
                    break;
                case 6: 
                    model.updateEnemyPegGrid("A2");
                    view.setEnemyMove("A2", model.getEnemyPegGrid().checkPeg("A2"));
                    break;
                case 7:
                    model.updateEnemyPegGrid("B2");
                    view.setEnemyMove("B2", model.getEnemyPegGrid().checkPeg("B2"));
                    break;
                case 8:
                    model.updateEnemyPegGrid("C2");
                    view.setEnemyMove("C2", model.getEnemyPegGrid().checkPeg("C2"));
                    break;
            }
        } catch (InvalidGridSpaceException e){}

        boolean invalid = true;
        Scanner scanner = new Scanner(System.in);
        while(invalid){    
            view.RoundMenu(scanner);
            String move = view.getCurrentMove();
            try{

                view.setCurrentResult(model.getPlayerPegGrid().checkPeg(move));
                model.updatePlayerPegGrid(view.getCurrentMove());

                invalid = false;
            } catch (InvalidGridSpaceException e){
                System.out.println("Please make sure your move is on the grid");
            }
        }

        System.out.println("Current peg board:");
        view.printPegGrid(model.getPlayerPegGrid().getGrid());
        view.printCurrentResult();
        round++;
        scanner.close();

    }


}
