import java.util.Random;

public class MatrixRain {

    public static void main(String[] args) throws InterruptedException {
        Random random = new Random();
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789@#$%^&*";

        while (true) {
            StringBuilder line = new StringBuilder();

            for (int i = 0; i < 80; i++) {
                if (random.nextInt(10) > 2) {
                    line.append(chars.charAt(random.nextInt(chars.length())));
                } else {
                    line.append(" ");
                }
            }

            // Random green color (works in terminals supporting ANSI colors)
            System.out.println("\u001B[32m" + line + "\u001B[0m");

            Thread.sleep(75);
        }
    }
}