/* *****************************************************************************
 *  Name:              Iuri Paiva
 *  Coursera User ID:  a41ec9d97e33f3a3b528322a39403dbf
 *  Last modified:     March 04, 2026
 **************************************************************************** */

import edu.princeton.cs.algs4.StdIn;
import edu.princeton.cs.algs4.StdRandom;

public class RandomWord {
    public static void main(String[] args) {
        String champion = null;
        int i = 0;

        while (!StdIn.isEmpty()) {
            String word = StdIn.readString();
            i++;

            if (StdRandom.bernoulli(1.0 / i)) {
                champion = word;
            }
        }
        System.out.println(champion);
    }
}
