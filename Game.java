import java.util.Scanner;
/**
 * Write a description of class Game here.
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
    
    public Game() {
        scan = new Scanner(System.in);
        numGuesses = 0;
        numRoundsWon = 0;
        quitGame = false;
    }
    
    public Game(Scanner s) {
        scan = s;
        numGuesses = 0;
        numRoundsWon = 0;
        quitGame = false;
    }
    
    public int getNumGuesses() {
        return numGuesses;
    }
    public int getNumRoundsWon() {
        return numRoundsWon;
    }
    public boolean getQuitGame() {
        return quitGame;
    }
    
    private void playAgain() {
        System.out.println("Do you want to play again? y/n:");
        String answer = scan.next();
        if (answer.equals("n")) {
            quitGame = true;
        }
    }
    
    private double getAverage() {
        double avg = 0.0;
        if (getNumRoundsWon() > 0) {
            avg = getNumGuesses() * (1.0/getNumRoundsWon());        
        }
        return avg;
    }
    
    public Scanner getScan() {
        return scan;
    }
    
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
