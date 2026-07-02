import java.util.Random;

public class HeadsOrTails {
    public static void main(String[] args) {
        System.out.println("Tossing a coin...");
        Random rand = new Random();
        int headsCount = 0;
        int tailsCount = 0;

        for (int i = 1; i <= 3; i++) {
            boolean isHeads = rand.nextBoolean();
            if (isHeads) {
                System.out.println("Round " + i + ": Heads");
                headsCount++;
            } else {
                System.out.println("Round " + i + ": Tails");
                tailsCount++;
            }
        }
        System.out.println("Heads: " + headsCount + ", Tails: " + tailsCount);
    }
}