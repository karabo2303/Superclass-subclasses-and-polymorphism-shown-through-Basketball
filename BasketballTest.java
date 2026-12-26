import java.util.Arrays;
import java.util.Random;

/** Test program: demonstrate polymorphism, toString() calls and sorting */
public class BasketballTest {
    public static void main(String[] args) {
        Random rand = new Random();
        //A superclass array can hold objects of either subclass
        BasketballPlayer[] players = new BasketballPlayer[10];

        // Randomly create a player for each position
        for (int i = 0; i < players.length; i++) {
            if (rand.nextBoolean()) {
                players[i] = new PointGuard("PG" + i,
                20 + rand.nextInt(15),           //age 20-34
                1.7 + rand.nextDouble() * 0.3,   //height 1.7-2m
                5 + rand.nextDouble() * 5);      //assits 5-10
            } else {
                players[i] = new Center("C" + i,
                20 + rand.nextInt(15),          //age 20-34
                2.00 + rand.nextDouble() * 0.3, //height 2.0-2.3m
                0.5 + rand.nextDouble() * 3);   //assists 0.5-3.5
            }
        }

        // Print unsorted players
        System.out.println("Unsorted Players:");
        for (BasketballPlayer player : players) {
            player.playStyle();                    //polymorphism: subclass version runs
            System.out.println(player.toString()); //explicit toString() call
            System.out.println(player);            //implicit toString() call
        }

        // Sort players by age
        Arrays.sort(players);

        // Print sorted players
        System.out.println("\nSorted Players (by Age):");
        for (BasketballPlayer player : players) {
            System.out.println(player);
        }

        // Complexity Analysis
        printComplexityAnalysis(players.length);
    }

    public static void printComplexityAnalysis(int n) {
        System.out.println("\n--- Time Complexity Analysis ---");

        System.out.println("Detailed Method (τ-notation): T(n) = c1*n*log(n) + c2*n + c3");
        System.out.println("Simplified Method: T(n) = n*log(n)");
        System.out.println("Big-O Notation: O(n log n)");
    }
}
