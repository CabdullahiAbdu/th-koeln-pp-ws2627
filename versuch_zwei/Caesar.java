import java.util.Scanner;

public class Caesar {
    private final int n;
    private final StringBuffer text;
    private final char mode;

    public Caesar(int n, StringBuffer text, char mode) {
        this.n = n;
        this.text = text;
        this.mode = mode;
    }

    public StringBuffer caesarMove() {
        StringBuffer result = new StringBuffer();
        int shift = (this.mode == 'd' || this.mode == 'D') ? -this.n : this.n;

        for (int i = 0; i < this.text.length(); i++) {
            char c = this.text.charAt(i);

            if ((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z')) {
                // 'A' for uppercase, 'a' for lowercase so both use the same formula
                char base = (c <= 'Z') ? 'A' : 'a';
                c = (char) (((c - base + shift + 26) % 26) + base);
            }

            result.append(c);
        }

        return result;
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            final int n = readValidInteger(scanner, "Please type in Key n (1-25):", 1, 25);

            System.out.println("Please type in your Text:");
            StringBuffer inputText = new StringBuffer(scanner.nextLine());

            char mode = readValidMode(scanner, "Encrypt (e) or Decrypt (d):");

            Caesar caesar = new Caesar(n, inputText, mode);
            StringBuffer result = caesar.caesarMove();
            System.out.println("Result: " + result);
        }
    }

    // Sub Methods
    private static int readValidInteger(Scanner scanner, String outputPrompt, int minValue, int maxValue) {
        int n = 0;
        while (n < minValue || n > maxValue) {
            System.out.println(outputPrompt);
            String input = scanner.nextLine();

            if (input.matches("-?[0-9]{1,9}")) {
                n = Integer.parseInt(input);
                if (n < minValue || n > maxValue) {
                    System.out.println("Error: Value must be between " + minValue + " and " + maxValue + ".");
                }
            } else {
                System.out.println("Error: Please enter a valid integer.");
            }
        }
        return n;
    }

    private static char readValidMode(Scanner scanner, String outputPrompt) {
        char mode = ' ';
        while (mode != 'e' && mode != 'E' && mode != 'd' && mode != 'D') {
            System.out.println(outputPrompt);
            String input = scanner.nextLine();

            if (input.matches("[eEdD]")) {
                mode = input.charAt(0);
            } else {
                System.out.println("Error: Please enter 'e' to encrypt or 'd' to decrypt.");
            }
        }
        return mode;
    }
}
