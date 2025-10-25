import java.util.Scanner;
/**
 * Runs the game 
 *
 * @author Christian Sepulveda & Markson Fraser
 * @version (a version number or a date)
 */
public class Game
{
    private Scanner scan;
    private int numGuesses;
    private int numRoundsWon;
    private boolean quitGame;
    
    /**
     * Initializes the variables 
     */
    public Game() {
        scan = new Scanner(System.in);
        numGuesses = 0;
        numRoundsWon = 0;
        quitGame = false;
    }
    
    /**
     * Initializes the variables
     * @param S allows for scanning
     */
    public Game(Scanner s) {
        scan = s;
        numGuesses = 0;
        numRoundsWon = 0;
        quitGame = false;
    }
    
    /**
     * Accesor for NumGuesses
     * @returns numGuesses
     */
    public int getNumGuesses() {
        return numGuesses;
    }
    /**
     * Accesor for NumRoundsWon
     * @returns NumRoundsWon
     */
    public int getNumRoundsWon() {
        return numRoundsWon;
    }
    /**
     * Accesor for QuitGame
     * @returns QuitGame
     */
    public boolean getQuitGame() {
        return quitGame;
    }
    /**
     * Accesor for getScan
     * @returns getScan
     */
    public Scanner getScan() {
        return scan;
    }
    
    /**
     * lets the user play again
     */
    private void playAgain() {
        System.out.println("Do you want to play again? y/n:");
        String answer = scan.next();
        if (answer.equals("n")) {
            quitGame = true;
        }
    }
    
    /**
     * gets the average
     * @return avg
     */
    private double getAverage() {
        double avg = 0.0;
        if (getNumRoundsWon() > 0) {
            avg = getNumGuesses() * (1.0/getNumRoundsWon());        
        }
        return avg;
    }
    
    /**
     * runs the game 
     */
    public void play() {
        while (getQuitGame() == false) {
            Round round = new Round(scan);
            round.play();
            if (round.getQuit() == false){
                numGuesses += round.getNumGuesses();
                if (round.getWin() == true) {
                    numRoundsWon++;
                }
            }
            playAgain();
        }
        System.out.println("Number of rounds won: " + getNumRoundsWon() + " Average number of guesses: " + getAverage());
    }
}
