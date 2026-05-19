// whit3633, Carson White
//Import Section
import java.util.Random;
import java.util.Scanner;

/*
 * Provided in this class is the neccessary code to get started with your game's implementation
 * You will find a while loop that should take your minefield's gameOver() method as its conditional
 * Then you will prompt the user with input and manipulate the data as before in project 2
 * 
 * Things to Note:
 * 1. Think back to Project 1 when we asked our user to give a shape. In this project we will be asking the user to provide a mode. Then create a minefield accordingly
 * 2. You must implement a way to check if we are playing in debug mode or not.
 * 3. When working inside your while loop think about what happens each turn. We get input, user our methods, check their return values. repeat.
 * 4. Once while loop is complete figure out how to determine if the user won or lost. Print appropriate statement.
 */

public class Main{

    public static void main(String[] args){
        Scanner s = new Scanner(System.in);

        // difficulty choice
        int difficulty = 0;
        while (difficulty == 0) {
            System.out.println("Enter Game difficulty: [1] easy [2] medium [3] hard");
            String input = s.nextLine();
            if (input.equals("1") || input.equals("2") || input.equals("3")) {
                difficulty = Integer.parseInt(input);
            } else {
                System.out.println("INVALID OPTION");
            }
        }

        int rows = 0;
        int cols = 0;
        int flags = 0;
        // applies difficulty to the field
        if (difficulty == 1) {
            Minefield minefield = new Minefield(5,5,5);
            rows = 5;
            cols = 5;
            flags = 5;
        }
        if (difficulty == 2) {
            Minefield minefield = new Minefield(9,9,12);
            rows = 9;
            cols = 9;
            flags = 12;
        }
        if (difficulty == 3) {
            Minefield minefield = new Minefield(20,20,40);
            rows = 20;
            cols = 20;
            flags = 40;
        }

        // Debug choice
        boolean debug = false;
        boolean chosen = false;
        while (chosen == false) { // loops until proper choice selected
            System.out.println("Play in Debug Mode? Debug: Y or N");
            String input = s.nextLine();
            if (input.equals("Y")) {
                debug = true;
                chosen = true;
            } else if (input.equals("N")) {
                chosen = true;
            } else {
                System.out.println("INVALID OPTION");
            }
        }


        // starting pos choice
        chosen = false;
        int x = 0;
        int y = 0;
        while (chosen == false) { // loops until proper starting coordinates chosen
            System.out.println("Enter starting coordinates: [x] [y]");
            String[] input = s.nextLine().split(" ");
            try {
                x = Integer.parseInt(input[0]);
                y = Integer.parseInt(input[1]);
                if (x >= 0 && x < rows && y >= 0 && y < cols) {
                    chosen = true; // valid choice
                } else {
                    System.out.println("INVALID OPTION");
                }
            } catch (NumberFormatException | ArrayIndexOutOfBoundsException e){ // catches non numbers and improper syntax
                System.out.println("INVALID OPTION");
            }
        }


        Minefield minefield = new Minefield(rows,cols,flags); // starts the minefield
        minefield.createMines(x,y,flags); // populates the field
        minefield.evaluateField();
        minefield.guess(x,y, false); // starting guess
        minefield.revealStartingArea(x,y);

        // main game loop, ends if game over
        while(!minefield.gameOver()){
            System.out.println(minefield); // print minefield every iteration
            if (debug) {
                minefield.debug();
            }

            boolean f = false;
            boolean deciding = true;
            while (deciding) { // loops until decision is made
                try {
                    System.out.println("Enter a coordinate and if you wish to place a flag (Remaining: " + minefield.getFlagsLeft() + "): [x] [y] [flag: \"true\"/\"false\"]");
                    String[] input = s.nextLine().split(" ");
                    x = Integer.parseInt(input[0]);
                    y = Integer.parseInt(input[1]);
                    f = Boolean.parseBoolean(input[2]);
                    if (x >= 0 && x < rows && y >= 0 && y < cols) {
                        deciding = false; // valid choice
                    } else {
                        System.out.println("INVALID OPTION");
                    }
                } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
                    System.out.println("INVALID OPTION");
                }
            }
            minefield.guess(x, y, f); // places guess
        }
        System.out.println(minefield);
        if (debug) {
            minefield.debug();
        }

    }

    
    
}
