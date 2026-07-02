import java.util.Random;
import java.util.Scanner;

public class HeadsOrTails {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // 1. 名前を聞く機能
        System.out.println("Who are you?");
        System.out.print("> ");
        String name = scanner.nextLine();
        System.out.println("Hello, " + name + "!");
        
        // 2. コイン投げ処理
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

        // 3. 結果表示
        System.out.println("Heads: " + headsCount + ", Tails: " + tailsCount);

        // 4. 勝敗判定機能（ユーザー名を使って表示）
        if (headsCount > tailsCount) {
            System.out.println(name + " won!");
        } else {
            System.out.println(name + " lost!");
        }
        
        scanner.close();
    }
}