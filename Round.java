import java.util.Scanner;
/**
 * Write a description of class Round here.
 *
 * @author Christian Sepulveda & Markson Fraser
 * @version (a version number or a date)
 */
public class Round
{
    private int secret;
    private int numGuesses;
    private boolean win;
    private boolean quit;
    private Scanner scan;
    
    public Round(Scanner s)
    {
        secret = 12345;
        numGuesses = 0;
        win = false;
        quit = false;
        scan = s;
    }
    
    public int getSecret() {
        return secret;
    }
    public int getNumGuesses() {
        return numGuesses;
    }
    public boolean getWin() {
        return win;
    }
    public boolean getQuit() {
        return quit;
    }
    public Scanner getScan() {
        return scan;
    }
    
    public int askForGuess() {
        System.out.println("Please enter a 5 number guess, or enter -1 to quit");
        int g = scan.nextInt();
        scan.nextLine();
        if (g == -1) {
            quit = true;
        } else {
            numGuesses +=1;
        }
        return g;
    }
    
    private void checkWin(int g) {
        if (g == secret) {
            win = true;
        }
    }
    
    public void play() {
        while (win == false && quit == false) {
            int guess = askForGuess();
            System.out.println(guess);
            checkWin(guess);
        }
        if (win == true) {
            System.out.println("You win! You took " + numGuesses + " guesses");
        } else if (quit == true) {
            System.out.println ("You quit... loser. You took "+numGuesses+ " guesses");
        }
    }
}
