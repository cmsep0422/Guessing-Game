/**
 * Checks to see if the players guess is valid and if some numbers are correct
 *
 * @author Christian Sepulveda & Markson Fraser
 * @version (a version number or a date)
 */
public class Guess {
    /**
     * Checks if Guess is valid
     * @param g is guess
     * @returns true when givin a valid digit
     */
    public static boolean checkGuess(int g) {
        if (g == -1) {
            return true;
        }
        if (g < 10000 || g > 99999) {
            System.out.println("Error - guess must be 5 digits");
            return false;
        }
        if (!hasUniqueDigits(g)) {
            System.out.println ("Error - guess must have unique digits");
            return false;
        }
        return true;
    }
    
    /**
     * checks if any of the numbers are correct
     * @param guess is the users guess
     * @param secret is the secret number that guess is compared to
     * @returns apples 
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
    
    /**
     * checks if any of the numbers are correct but in the wrong spot
     * @param guess is the users guess
     * @param secret is the secret number that guess is compared to
     * @returns oranges
     */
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
                    }
                }
            }
        }
        return oranges;
    }
    
    /**
     * Checks to see if the useres guess has unique digits
     * @param num is the secret number
     * @return true if the number has unique numbers
     */
    public static boolean hasUniqueDigits (int num) {
        String numStr = Integer.toString(num);
        for (int i = 0; i < numStr.length(); i++) {
            for (int j = i +1; j < numStr.length(); j++) {
                if (numStr.charAt(i) == numStr.charAt(j)) {
                    return false;
                }
            }
        }
        return true;
    }
}
