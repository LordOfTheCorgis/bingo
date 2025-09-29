import java.util.Scanner;

public class bingo {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("What did Ringo say to Bingo? ");
            String response = scanner.nextLine();

            if (response.equals("B-B-B-Bingo")) {
                System.out.println("");
                for (int i = 0; i < 5; i++) {
                    System.out.println("B-B-B-Bingo");
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }
    }
}