/**
 * Write a description of class Guess here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Guess {
    /**
     * Constructor for objects of class Guess
     */
    public static boolean checkGuess(int g) {
        if (g == -1) {
            return true;
        }
        if (g < 10000 || g > 99999) {
            System.out.println("Error - guess must be 5 digits");
            return false;
        }
        return true;
    }
    
    /**
     * An example of a method - replace this comment with your own
     *
     * @param  y  a sample parameter for a method
     * @return    the sum of x and y
     */
    public static int countApples(int guess, int secret) {
        int apples = 0;
        for (int i = 0; i < 5; i++) {
            int guessDigit = guess % 10;
            int secretDigit = secret % 10;
            if (guessDigit == secretDigit) {
                apples++;
            }
            guess /= 10;
            secret /= 10;
        }
        return apples;
    }
    
    public static int countOranges (int guess, int secret) {
        int[] guessDigits = new int[5];
        int[] secretDigits = new int[5];
        boolean[] matchedGuess = new boolean[5];
        boolean[] matchedSecret = new boolean[5];
        for (int i = 4; i >= 0; i--) {
            guessDigits[i] = guess % 10;
            secretDigits[i] = secret % 10;
            guess /= 10;
            secret /= 10;
        }
        for (int i = 0; i < 5; i++) {
            if (guessDigits[i] == secretDigits[i]) {
                matchedGuess[i] = true;
                matchedSecret[i] = true;
            }
        }
        int oranges = 0;
        for (int i = 0; i < 5; i++) {
            if (!matchedGuess[i]) {
                for (int j = 0; j < 5; j++) {
                    if (!matchedSecret[j] && guessDigits[i] == secretDigits[j]) {
                        oranges++;
                        matchedSecret[j] = true;
                        break;
                    }
                }
            }
        }
        return oranges;
    }
}
