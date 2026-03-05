/* *****************************************************************************
 *  Name:              Iuri Paiva
 *  Coursera User ID:  a41ec9d97e33f3a3b528322a39403dbf
 *  Last modified:     March 04, 2026
 **************************************************************************** */

public class HelloGoodbye {
    public static void main(String[] args) {
        String nome1 = args[0];
        String nome2 = args[1];
        System.out.println(String.format("Hello %s and %s.", nome1, nome2));
        System.out.println(String.format("Goodbye %s and %s.", nome2, nome1));
    }
}
