import java.util.Scanner;
import java.util.Random;
/**
 * sets the events of what happenes every round.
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
    /**
     * initializes instance variables
     */
    public Round(Scanner s)
    {
        secret = generateSecret();
        numGuesses = 0;
        win = false;
        quit = false;
        scan = s;
    }
    
    /**
     * Accesor for Secret
     * @returns Secret
     */
    public int getSecret() {
        return secret;
    }
    /**
     * Accesor for NumGuesses
     * @returns NumGuesses
     */
    public int getNumGuesses() {
        return numGuesses;
    }
    /**
     * Accesor for Win
     * @returns Win
     */
    public boolean getWin() {
        return win;
    }
    /**
     * Accesor for Quit
     * @returns Quit
     */
    public boolean getQuit() {
        return quit;
    }
    /**
     * Accesor for Scan
     * @returns Scan
     */
    public Scanner getScan() {
        return scan;
    }
    
    /**
     * asks for the users guess
     * @returns g which is the guess
     */
    public int askForGuess() {
        int g = 0;
        boolean validGuess = false;
        while(!validGuess) {
            System.out.println("Please enter a 5 number guess, or enter -1 to quit");
            g = scan.nextInt();
            scan.nextLine();
            validGuess = Guess.checkGuess(g);
        }
        if (g == -1) {
            quit = true;
        } else {
            numGuesses +=1;
        }
        return g;
    }
    
    /**
     * checks if the user won or not
     */
    private void checkWin(int g) {
        if (g == secret) {
            win = true;
        } else if (g != -1) {
            int apples = Guess.countApples(g, secret);
            int oranges = Guess.countOranges(g, secret);
            printResults(apples, oranges);
        }
    }
    
    /**
     * plays the game
     */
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
    
    /**
     * prints the result of the round
     * @param oranges the ammount of correct numbers in the wrong plare
     * @param the ammount of correct numbers in the correct places
     */
    private void printResults(int apples, int oranges) {
        if (apples == 0 && oranges == 0) {
            System.out.println ("nada");
            return;
        }
        for (int i = 0; i < apples; i++) {
            System.out.print("apple ");
        }
        for (int i = 0; i < oranges; i++) {
            System.out.print("orange ");
        }
        System.out.println();
    }
    
    /**
     * generates a random secret number
     * @returns num which is the secret number
     */
    private int generateSecret() {
        Random rand = new Random();
        int num = 10000 + rand.nextInt(90000);
        while (!Guess.hasUniqueDigits(num)) {
            num = 10000 + rand.nextInt(90000);
        }
        return num;
    }
}
