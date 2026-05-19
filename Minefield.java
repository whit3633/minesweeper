// whit3633, Carson White
// Import Section
import java.util.Random;

public class Minefield {
    /**
    Global Section
    */
    public static final String ANSI_YELLOW_BRIGHT = "\u001B[33;1m";
    public static final String ANSI_YELLOW = "\u001B[33m";
    public static final String ANSI_BLUE_BRIGHT = "\u001b[34;1m";
    public static final String ANSI_BLUE = "\u001b[34m";
    public static final String ANSI_RED_BRIGHT = "\u001b[31;1m";
    public static final String ANSI_RED = "\u001b[31m";
    public static final String ANSI_GREEN = "\u001b[32m";
    public static final String ANSI_PURPLE = "\u001b[35m";
    public static final String ANSI_CYAN = "\u001b[36m";
    public static final String ANSI_WHITE_BACKGROUND = "\u001b[47m";
    public static final String ANSI_PURPLE_BACKGROUND = "\u001b[45m";
    public static final String ANSI_GREY_BACKGROUND = "\u001b[0m";

    /* 
     * Class Variable Section
     * 
    */
    private Cell[][] minefield;
    private int flags;
    private int mines;


    /*Things to Note:
     * Please review ALL files given before attempting to write these functions.
     * Understand the Cell.java class to know what object our array contains and what methods you can utilize
     * Understand the StackGen.java interface to know what type of stack you will be working with and methods you can utilize
     * Understand the QGen.java interface to know what type of queue you will be working with and methods you can utilize
     */
    
    /**
     * Minefield
     * 
     * Build a 2-d Cell array representing your minefield.
     * Constructor
     * @param rows       Number of rows.
     * @param columns    Number of columns.
     * @param flags      Number of flags, should be equal to mines
     */
    public Minefield(int rows, int columns, int flags) {
        minefield = new Cell[rows][columns];
        // creates array for minefield
        for (int i=0; i<rows; i++) {
            for (int j=0; j<columns; j++) {
                minefield[i][j] = new Cell(false, "0");
            }
        }
        this.flags = flags;
        this.mines = flags;
    }



    /**
     * evaluateField
     * 
     *
     * @function:
     * Evaluate entire array.
     * When a mine is found check the surrounding adjacent tiles. If another mine is found during this check, increment adjacent cells status by 1.
     * 
     */
    public void evaluateField() {
        // loops through whole array, increments all adjacent cells to a mine by 1
        for (int i = 0; i<minefield.length; i++) {
            for (int j = 0; j<minefield[i].length; j++) {
                Cell current = minefield[i][j];
                if (current.getStatus().equals("M")) { // if mine found start adjacent incrementation
                    if (i-1 >= 0 && j-1 >= 0) { // top left adjacent cell, checks bounds
                        if (!(minefield[i-1][j-1].getStatus().equals("M"))) { // skips if cell is a mine
                            minefield[i - 1][j - 1].setStatus(Integer.toString(Integer.parseInt(minefield[i - 1][j - 1].getStatus()) + 1));
                        }
                    }
                    if (j-1 >= 0) { // mid left adjacent cell
                        if (!(minefield[i][j-1].getStatus().equals("M"))) {
                            minefield[i][j - 1].setStatus(Integer.toString(Integer.parseInt(minefield[i][j - 1].getStatus()) + 1));
                        }
                    }
                    if (i-1 >= 0) { // mid top adjacent cell
                        if (!(minefield[i-1][j].getStatus().equals("M"))) {
                            minefield[i - 1][j].setStatus(Integer.toString(Integer.parseInt(minefield[i - 1][j].getStatus()) + 1));
                        }
                    }
                    if (i+1 < minefield.length) { // mid bottom adjacent cell
                        if (!(minefield[i+1][j].getStatus().equals("M"))) {
                            minefield[i + 1][j].setStatus(Integer.toString(Integer.parseInt(minefield[i + 1][j].getStatus()) + 1));
                        }
                    }
                    if (j+1 < minefield[i].length) { // mid right adjacent cell
                        if (!(minefield[i][j+1].getStatus().equals("M"))) {
                            minefield[i][j + 1].setStatus(Integer.toString(Integer.parseInt(minefield[i][j + 1].getStatus()) + 1));
                        }
                    }
                    if (i-1 >= 0 && j+1 < minefield[i].length) { // top right adjacent cell
                        if (!(minefield[i-1][j+1].getStatus().equals("M"))) {
                            minefield[i - 1][j + 1].setStatus(Integer.toString(Integer.parseInt(minefield[i - 1][j + 1].getStatus()) + 1));
                        }
                    }
                    if (i+1 < minefield.length && j-1 >= 0) { // bottom left adjacent cell
                        if (!(minefield[i+1][j-1].getStatus().equals("M"))) {
                            minefield[i + 1][j - 1].setStatus(Integer.toString(Integer.parseInt(minefield[i + 1][j - 1].getStatus()) + 1));
                        }
                    }
                    if (i+1< minefield.length && j+1 < minefield[i].length) { // bottom right adjacent cell
                        if (!(minefield[i+1][j+1].getStatus().equals("M"))) {
                            minefield[i + 1][j + 1].setStatus(Integer.toString(Integer.parseInt(minefield[i + 1][j + 1].getStatus()) + 1));
                        }
                    }

                }
            }
        }
    }

    /**
     * createMines
     * 
     * Randomly generate coordinates for possible mine locations.
     * If the coordinate has not already been generated and is not equal to the starting cell set the cell to be a mine.
     * utilize rand.nextInt()
     * 
     * @param x       Start x, avoid placing on this square.
     * @param y        Start y, avoid placing on this square.
     * @param mines      Number of mines to place.
     */
    public void createMines(int x, int y, int mines) {
        int randX;
        int randY;
        Random rand = new Random();
        int count = 0;
        while (count < mines) { // loops until enough mines are placed
            randX = rand.nextInt(minefield.length);
            randY = rand.nextInt(minefield[0].length);
            if (randX != x && randY != y && (!(minefield[randX][randY].getStatus().equals("M")))) { // ensures its not in the starting pos or on top of another mine
                minefield[randX][randY].setStatus("M");
                count++;
            }
        }

    }

    /**
     * guess
     * 
     * Check if the guessed cell is inbounds (if not done in the Main class). 
     * Either place a flag on the designated cell if the flag boolean is true or clear it.
     * If the cell has a 0 call the revealZeroes() method or if the cell has a mine end the game.
     * At the end reveal the cell to the user.
     * 
     * 
     * @param x       The x value the user entered.
     * @param y       The y value the user entered.
     * @param flag    A boolean value that allows the user to place a flag on the corresponding square.
     * @return boolean Return false if guess did not hit mine or if flag was placed, true if mine found.
     */
    public boolean guess(int x, int y, boolean flag) {
        if (flag) { // if flag set to F
            if (flags > 0) { // ensures player has available flags
                if (minefield[x][y].getStatus().equals("F")) {
                    System.out.println("You cannot place a flag on a flag!");
                    return false;
                }
                minefield[x][y].setStatus("F");
                flags -= 1;
            } else {
                System.out.println("You are out of flags!");
                return false;
            }

        }
        if (minefield[x][y].getStatus().equals("M")) { // if mine reveal it and return true
            minefield[x][y].setRevealed(true);
            return true;
        }
        if (minefield[x][y].getStatus().equals("0")) { // if zero then call reveal zeros
            this.revealZeroes(x,y);
        }
        // reveal
        minefield[x][y].setRevealed(true);
        return false;
    }

    public int getFlagsLeft() {
        return flags;
    }

    /**
     * gameOver
     * 
     * Ways a game of Minesweeper ends:
     * 1. player guesses a cell with a mine: game over -> player loses
     * 2. player has revealed the last cell without revealing any mines -> player wins
     * 
     * @return boolean Return false if game is not over and squares have yet to be revealed, otherwise return true.
     */
    public boolean gameOver() {
        int revealCount = 0;
        // loop through entire array and count num of reveals
        for (int i = 0; i<minefield.length; i++) {
            for (int j = 0; j < minefield[i].length; j++) {
                Cell current = minefield[i][j];
                // if not a flag and is revealed then add to reveal count
                if (current.getRevealed() && !current.getStatus().equals("F")) {
                    revealCount++;
                    if (current.getStatus().equals("M")) { // if mine is found revealed then game is over, player hit a mine
                        System.out.println("Game over! You lose.");
                        return true;
                    }
                }

            }
        }
        // if num of reveals + num of mines equals total board size then player wins
        if (revealCount + mines == (minefield.length * minefield[0].length)) {
            System.out.println("Game over! You win.");
            return true;
        }
        return false;
    }

    /**
     * Reveal the cells that contain zeroes that surround the inputted cell.
     * Continue revealing 0-cells in every direction until no more 0-cells are found in any direction.
     * Utilize a STACK to accomplish this.
     *
     * This method should follow the psuedo-code given in the lab writeup.
     * Why might a stack be useful here rather than a queue?
     *
     * @param x      The x value the user entered.
     * @param y      The y value the user entered.
     */
    public void revealZeroes(int x, int y) {
        Stack1Gen<int[]> stack = new Stack1Gen<>();
        stack.push(new int[]{x,y}); // starts stack with inputted cell

        while (!(stack.isEmpty())) {
            // remove and reveal cell
            int[] top = stack.pop();
            int xPos = top[0];
            int yPos = top[1];
            minefield[xPos][yPos].setRevealed(true);

            if (xPos-1 >= 0) { // if adjacent cell is in bounds, not revealed and equals 0 then push it to the stack
                if (minefield[xPos-1][yPos].getStatus().equals("0") && minefield[xPos-1][yPos].getRevealed() == false) {
                    stack.push(new int[]{xPos - 1, yPos});
                }
            }
            if (xPos+1 < minefield.length) { // if adjacent cell is in bounds, not revealed and equals 0 then push it to the stack
                if (minefield[xPos+1][yPos].getStatus().equals("0") && minefield[xPos+1][yPos].getRevealed() == false) {
                    stack.push(new int[]{xPos + 1, yPos});
                }
            }
            if (yPos-1 >= 0) { // if adjacent cell is in bounds, not revealed and equals 0 then push it to the stack
                if (minefield[xPos][yPos-1].getStatus().equals("0") && minefield[xPos][yPos-1].getRevealed() == false) {
                    stack.push(new int[]{xPos, yPos - 1});
                }
            }
            if (yPos+1 < minefield[0].length) { // if adjacent cell is in bounds, not revealed and equals 0 then push it to the stack
                if (minefield[xPos][yPos+1].getStatus().equals("0") && minefield[xPos][yPos+1].getRevealed() == false) {
                    stack.push(new int[]{xPos, yPos + 1});
                }
            }
        }

    }

    /**
     * revealStartingArea
     *
     * On the starting move only reveal the neighboring cells of the initial cell and continue revealing the surrounding concealed cells until a mine is found.
     * Utilize a QUEUE to accomplish this.
     * 
     * This method should follow the psuedo-code given in the lab writeup.
     * Why might a queue be useful for this function?
     *
     * @param x     The x value the user entered.
     * @param y     The y value the user entered.
     */
    public void revealStartingArea(int x, int y) {
        Q1Gen<int[]> queue = new Q1Gen<>();
        queue.add(new int[]{x,y}); // initiate queue with inputted value

        while (queue.length() > 0)  {
            // remove first in queue
            int[] out = queue.remove();
            int xPos = out[0];
            int yPos = out[1];
            // stop loop if mine is found
            if (minefield[xPos][yPos].getStatus().equals("M")) {
                return;
            }
            // reveal current spot and add adjacent spots to queue
            minefield[xPos][yPos].setRevealed(true);
            if (xPos-1 >= 0) {
                if (minefield[xPos-1][yPos].getRevealed() == false) {
                    queue.add(new int[]{xPos - 1, yPos});
                }
            }
            if (xPos+1 < minefield.length) {
                if (minefield[xPos+1][yPos].getRevealed() == false) {
                    queue.add(new int[]{xPos + 1, yPos});
                }
            }
            if (yPos-1 >= 0) {
                if (minefield[xPos][yPos-1].getRevealed() == false) {
                    queue.add(new int[]{xPos, yPos - 1});
                }
            }
            if (yPos+1 < minefield[0].length) {
                if (minefield[xPos][yPos+1].getRevealed() == false) {
                    queue.add(new int[]{xPos, yPos + 1});
                }
            }
        }


    }

    /**
     * For both printing methods utilize the ANSI color codes provided! 
     * 
     * 
     * 
     * 
     * 
     * debug
     *
     * @function This method should print the entire minefield, regardless if the user has guessed a square.
     * This method should print out when debug mode has been selected. It is very similar to the toString method below.
     */
    public void debug() {
        String out = " "; // offsets numerated row to line up with columns
        // numerates the top row
        for (int r = 0; r <minefield.length; r++) {
            if (minefield.length > 9 && r < 10) {
                out += " ";
            }
            out += " " + r;
        }

        // loop through entire array
        for (int i=0; i<minefield.length; i++) {
            out += "\n" + i + " "; // every new row add a new line and numerate it
            // if minefield bigger than 9 then increase number offset to align with columns
            if (minefield.length > 9 && i < 10) {
                out += " ";
            }
            for (int j=0; j<minefield[i].length; j++) {
                Cell current = minefield[i][j];

                // color picker
                String color = "";
                if (current.getStatus().equals("0")) {
                    color = ANSI_YELLOW;
                }
                if (current.getStatus().equals("1")) {
                    color = ANSI_BLUE;
                }
                if (current.getStatus().equals("2")) {
                    color = ANSI_CYAN;
                }
                if (current.getStatus().equals("3")) {
                    color = ANSI_PURPLE;
                }
                if (current.getStatus().equals("4")) {
                    color = ANSI_GREEN;
                }
                if (current.getStatus().equals("5")) {
                    color = ANSI_YELLOW_BRIGHT;
                }
                if (current.getStatus().equals("6")) {
                    color = ANSI_BLUE_BRIGHT;
                }
                if (current.getStatus().equals("7")) {
                    color = ANSI_RED_BRIGHT;
                }
                if (current.getStatus().equals("8")) {
                    color = ANSI_RED;
                }
                if (current.getStatus().equals("M")) {
                    color = ANSI_RED_BRIGHT;
                }
                if (current.getStatus().equals("F")) {
                    color = ANSI_GREEN;
                }
                out += color + current.getStatus() + ANSI_GREY_BACKGROUND; // adds cell with appropiate color
                out += ' ';
                if (minefield.length > 9) { // increases offset if minefield is bigger than 9 to align with columns
                    out += ' ';
                }
            }
        }
        System.out.println(out);

    }

    /**
     * toString
     *
     * @return String The string that is returned only has the squares that has been revealed to the user or that the user has guessed.
     */
    @Override
    public String toString() {
        String out = " "; // offsets numerated row to line up with columns
        // numerates the top row
        for (int r = 0; r <minefield.length; r++) {
            if (minefield.length > 9 && r < 10) {
                out += " ";
            }
            out += " " + r;
        }
        for (int i=0; i<minefield.length; i++) {
            out += "\n" + i + " "; // every new row add a new line and numerate it
            // if minefield bigger than 9 then increase number offset to align with columns
            if (minefield.length > 9 && i < 10) {
                out += " ";
            }
            for (int j=0; j<minefield[i].length; j++) {
                Cell current = minefield[i][j];
                // color picker
                String color = "";
                if (current.getStatus().equals("0")) {
                    color = ANSI_YELLOW;
                }
                if (current.getStatus().equals("1")) {
                    color = ANSI_BLUE;
                }
                if (current.getStatus().equals("2")) {
                    color = ANSI_CYAN;
                }
                if (current.getStatus().equals("3")) {
                    color = ANSI_PURPLE;
                }
                if (current.getStatus().equals("4")) {
                    color = ANSI_GREEN;
                }
                if (current.getStatus().equals("5")) {
                    color = ANSI_YELLOW_BRIGHT;
                }
                if (current.getStatus().equals("6")) {
                    color = ANSI_BLUE_BRIGHT;
                }
                if (current.getStatus().equals("7")) {
                    color = ANSI_RED_BRIGHT;
                }
                if (current.getStatus().equals("8")) {
                    color = ANSI_RED;
                }
                if (current.getStatus().equals("M")) {
                    color = ANSI_RED_BRIGHT;
                }
                if (current.getStatus().equals("F")) {
                    color = ANSI_GREEN;
                }

                if (current.getRevealed()) { // if revealed then add to out, if not then put placeholder
                    out += color + current.getStatus() + ANSI_GREY_BACKGROUND;
                } else {
                    out += "-";
                }
                out += ' ';
                if (minefield.length > 9) { // increases offset if minefield is bigger than 9 to align with columns
                    out += ' ';
                }
            }
        }
        return out;
    }

}
